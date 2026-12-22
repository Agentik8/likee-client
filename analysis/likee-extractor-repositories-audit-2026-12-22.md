# Likee external extractor audit — 2026-12-22

## Executive result

The reviewed repositories do not reveal a separate unauthenticated public MP4 endpoint. They converge on two routes:
- creator-feed metadata from `getUserVideo`, where Likee currently returns `videoUrl: null`;
- public share-page extraction, where a short Share URL may expose an embedded direct MP4.

This distinction matches our device traces and determines the next useful experiment.

## Repository-level findings

### assa83/likee-scraper-api

Repository: https://github.com/assa83/likee-scraper-api

This is an integration example, not the scraper implementation. It calls the hosted Apify Actor `lagenuina_agency/likee-scraper` and requires an Apify account/token.

Actor documentation: https://apify.com/lagenuina_agency/likee-scraper

The Actor documents:
- share URLs such as `https://likee.video/v/...` and `https://l.likee.video/v/...`;
- canonical post pages, profiles and `username/postId`;
- `videoUrl` / `downloadUrl` can contain direct MP4 for share links;
- profile-feed rows have empty `videoUrl` / `downloadUrl` because Likee does not expose media URLs there.

Thus it is not a direct fix for a bare numeric post ID resolved only through a creator feed. It is the strongest candidate only if we can obtain a valid Share URL for the same post.

A separate current Actor's documentation reports checking 700 profile-feed videos and finding no playable URL, plus `system busy` on public hashtag/trending/comment endpoints. This independently aligns with our observations, but is third-party reporting, not official Likee documentation.

### tailsjs/likee-api-wrapper

Repository: https://github.com/tailsjs/likee-api-wrapper

Its `download(uri)`:
1. Fetches the supplied share URL as HTML.
2. Parses the last `head script` element.
3. Slices the script payload at a fixed offset and JSON-parses it.
4. Reads `video_url`.
5. Fetches the MP4 bytes directly.

If `video_url` is empty, it treats the content as a photo post and reads `all_image`.

This is brittle (fixed script position/offset), has no alternate media API, and depends on the public share page embedding the URL. Its `getVideoInfo` calls the same REST endpoint already tested by us.

### yt-dlp

Source: https://github.com/yt-dlp/yt-dlp/blob/master/yt_dlp/extractor/likee.py

The extractor fetches the public video page, parses `window.data`, reads `video_url` or `originVideoInfo.video_url`, and creates a no-watermark candidate by removing the `_4` suffix. Its profile extractor uses `getUserVideo` only to enumerate post IDs. It does not expose a separate MP4 API.

### Caff1982/LikeeScraper

Repository: https://github.com/Caff1982/LikeeScraper

This older Python project uses Selenium to open a creator profile and click the first video to discover the creator UID. It then calls the same public `getUserVideo` endpoint. Its downloader simply takes `video['videoUrl']`, removes `_4`, and downloads that URL. It has no fallback that derives a media URL when the API field is null. It therefore reproduces the same dependency as our current app, not a new solution.

### mobihut/likee-video-downloader

Repository: https://github.com/mobihut/likee-video-downloader

The README advertises a PHP downloader for only two canonical page URL patterns, with user-agent sensitivity and no watermark-free support. The repository currently exposes only a README at its root; the implementation is not available there for code audit. No evidence of an independent media endpoint.

### prosoralex/likee-video-scraper-apify-actor

Repository: https://github.com/prosoralex/likee-video-scraper-apify-actor

The README explicitly says the Actor source is closed and the repository contains only usage docs/client examples. It says Likee's media endpoint refuses every video tested and `videoFileUrl` remains null. This is another metadata-only route, not a solution for direct MP4 retrieval.

## Match against our failing test case

Known post ID: `7722033466458284868`.

Our observations:
- `getUserVideo` succeeds and returns metadata, but `videoUrl` is JSON null.
- `getVideoInfo` returns `52010 / system busy`.
- Canonical page `https://likee.video/@SmollBoss/video/7722033466458284868` returned `Page Not Available` for tested browser user agents.
- No valid short Share URL/code for this exact post is present in the current evidence.

Therefore none of the reviewed source projects demonstrates how to turn this bare post ID into an MP4 under the observed conditions. Apify's share-link mode is the only distinct path worth validating, but requires the actual Share URL for this post and a user-provided Apify token/authorized account. No token should be embedded in the Android APK or committed to the repository.

## Recommended implementation

1. Keep profile enumeration on the existing Likee API.
2. Add optional public Share URL input, separate from numeric post ID.
3. If an Apify integration is enabled, call it through a backend/proxy that keeps the API token out of the APK. Parse the Actor dataset's `videoUrl` only when non-empty and validate HTTPS/media host before use.
4. If only a canonical post URL or numeric ID is available and the Actor returns no media URL, preserve the explicit unavailable state; do not synthesize an MP4 URL.
5. Do not copy the old wrapper's fixed-offset HTML parser. Our existing parser already handles `window.data`, and the tested page itself is unavailable.

## Confidence

- High: `tailsjs`, yt-dlp and Caff1982 all depend on public page/API data already attempted, not an independent media endpoint.
- High: `assa83` is an Apify client example; its hosted Actor distinguishes share-link MP4 URLs from empty profile-feed URLs.
- High: `prosoralex` is metadata-only and explicitly documents null media URLs.
- Medium: the share-link route may work for our particular post; no valid Share URL for post `7722033466458284868` has been tested.
