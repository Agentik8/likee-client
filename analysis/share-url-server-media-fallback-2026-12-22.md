# Likee share-page media URL path — corrected audit, 2026-12-22

## Confirmed distinction: profile feed vs share page

The profile-feed endpoint `videoApi/getUserVideo` returns creator metadata and post IDs, but current independent scraper documentation says creator feeds do not include Share links or direct video files. A separate recent Apify scraper explicitly describes its output as: direct media URL only for Share-link inputs; creator-feed records have neither a Share link nor a video file. Another independent scraper documents the same separation. These are third-party observations, not an official Likee contract, but they agree with the project's own REST diagnostics.

Sources:
- https://apify.com/cleanscrape/likee-scraper — says creator feeds have no Share links or video files; Share-link input can yield direct media URL.
- https://apify.com/steadyscrape/likee-scraper — reports public creator-feed API returns no playable `videoUrl` in its tested sample.
- https://fetchdata.me/a/likee-scraper/ — says Share-link inputs yield `media.videoUrl`, while creator-profile video records have it empty.

## What the repository already supports

`MainActivity.search()` already treats any URL pasted into the search field as a playback input and launches `PlayerActivity` with the `shareUrl` extra. `PlayerActivity` calls `Api.resolveInputUrl(shareUrl)`, which delegates to the HTTPS-only `Api.resolveShareUrl()` implementation. That resolver follows Likee redirects and searches the resulting HTML for a direct MP4 URL.

Therefore, the actual Share-link playback path existed before commit `dd6cff5`. The profile-feed `shareUrl` field addition in that commit was not supported by the observed current feed schema and did not establish a new working route.

## Correction applied

The unsupported `shareUrl` field and profile-item fallback were removed from `Api.Video`/`Api.resolve()` in commit `9cc4e92a51f282df63b483a587b16b6da921fd16`. The existing direct Share-link input path remains unchanged.

## Current technical conclusion

- Profile enumeration: available, but media URL absent in current observed responses.
- Share-link playback: an existing code path attempts to extract the server MP4 from the Share page; live validation of current Likee HTML remains outstanding.
- Numeric `postId` to opaque short Share token: no verified derivation found.
- `getVideoInfo`: still returns the previously observed `52010` error in this project.
- Internal `PCS_KKBatchGetVideoPost` remains the strongest code-level route to investigate for automatic playback from profile results; it carries `VideoPost.videoUrl`, but its YY/PCS transport and service-token setup are not restored.

No local-cache route is used or proposed.
