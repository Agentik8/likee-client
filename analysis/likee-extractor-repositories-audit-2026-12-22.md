# Likee external extractor audit — 2026-12-22

## Executive result

The most relevant finding is a hard distinction between creator-feed metadata and a public share-page media URL.

- `getUserVideo` returns creator-feed metadata. Likee's current public behavior can leave `videoUrl` null; this matches our device traces.
- The current Apify actor used by `assa83/likee-scraper-api` explicitly documents that direct MP4 URLs are returned for share links, but are empty for profile-feed videos.
- Therefore the Apify actor is not a direct fix for a bare numeric `postId` when the actor can only resolve the item from a creator feed. It becomes a useful candidate if we can provide a valid public Share URL (short `likee.video/v/...` or `l.likee.video/v/...`) for the same post.
- The old `tailsjs/likee-api-wrapper` does not implement a separate media API. Its `download()` fetches the share page HTML, parses the last script in `head`, reads `video_url`, then downloads that URL. This is the same legacy `window.data`/share-page strategy already attempted in our Java implementation; current `Page Not Available` pages defeat it.
- yt-dlp's current Likee extractor likewise parses `window.data` and `video_url` from the public video page. It also constructs profile video URLs from `getUserVideo` IDs. It does not reveal a separate hidden media endpoint.

## Repository-level findings

### assa83/likee-scraper-api

Repository: https://github.com/assa83/likee-scraper-api

This repository is an integration example, not the scraper implementation. It calls the Apify Actor `lagenuina_agency/likee-scraper` and requires an Apify account/token. Its own README example is metadata-oriented; the Actor page is the source of the video media behavior.

Actor documentation:
https://apify.com/lagenuina_agency/likee-scraper

Documented input forms include:
- Share URLs: `https://likee.video/v/...`, `https://l.likee.video/v/...`
- Canonical post pages: `https://likee.video/@user/video/<postId>`
- Profile URLs and `username/postId`

Documented output:
- For share links, `videoUrl` / `downloadUrl` can contain a direct MP4.
- For profile-feed videos, `videoUrl` and `downloadUrl` are empty because Likee does not expose the media URL there.

A second current Apify actor's public documentation reports checking 700 videos and observing empty `videoUrl` in profile-feed responses, plus `system busy` on public hashtag/trending/comment endpoints. This independently aligns with our device observations, though it is third-party reporting, not official Likee documentation.

### tailsjs/likee-api-wrapper

Repository: https://github.com/tailsjs/likee-api-wrapper

The source of `download(uri)`:
1. Fetches the supplied share URL as HTML.
2. Parses the last `head script` element.
3. Slices the script payload at a fixed offset and JSON-parses it.
4. Reads `mediaData.video_url`.
5. Fetches the MP4 bytes directly.

If `video_url` is empty, it treats the content as a photo post and reads `all_image`.

This code is brittle (fixed script position/offset), has no alternate API endpoint for MP4, and depends on the public share page embedding the media URL. The wrapper's `getVideoInfo` calls the same public `getVideoInfo` REST endpoint already tested by us; it is not a new route.

### yt-dlp

Source: https://github.com/yt-dlp/yt-dlp/blob/master/yt_dlp/extractor/likee.py

The current extractor:
- Fetches the public video page.
- Parses `window.data`.
- Reads `video_url` or `originVideoInfo.video_url`.
- Generates a no-watermark candidate by removing the `_4` suffix from the URL.
- Uses `getUserVideo` only to enumerate a creator's post IDs.

This confirms the standard open-source extractor path is page-embedded media data, not a separate public MP4 API.

## Match against our failing test case

Known post ID: `7722033466458284868`.

Our observations:
- `getUserVideo` succeeds and returns the post metadata, but `videoUrl` is JSON null.
- `getVideoInfo` returns `52010 / system busy`.
- Canonical page `https://likee.video/@SmollBoss/video/7722033466458284868` returned `Page Not Available` for tested browser user agents.
- No valid short Share URL/code for this exact post is present in the current evidence.

Therefore none of the reviewed source projects demonstrates a way to turn this bare post ID into an MP4 under the observed conditions. Apify's share-link mode is the only distinct path worth validating next, but it requires the actual Share URL for this same post and a user-provided Apify token/authorized account. No token should be embedded in the Android APK or committed to the repository.

## Recommended implementation

1. Keep profile enumeration on the existing Likee API.
2. Add an optional input field for a user-supplied public Share URL, separate from the numeric post ID.
3. If an Apify integration is enabled, call it through a backend/proxy that keeps the API token out of the APK. Parse the Actor dataset's `videoUrl` only when non-empty and validate HTTPS/media host before use.
4. If only a canonical post URL or numeric ID is available and the Actor returns no media URL, preserve the current explicit unavailable state; do not synthesize an MP4 URL.
5. Do not copy the old wrapper's fixed-offset HTML parser as a new implementation; our existing parser already handles `window.data` and the page itself is currently unavailable.

## Confidence

- High: `tailsjs` uses page HTML parsing, not an independent media endpoint.
- High: `assa83` repository is an Apify client example and delegates to an Actor.
- High: current Actor docs distinguish share-link MP4 URLs from empty profile-feed URLs.
- Medium: the share-link route may work for our particular post; it has not been tested with a valid Share URL for post `7722033466458284868`.
