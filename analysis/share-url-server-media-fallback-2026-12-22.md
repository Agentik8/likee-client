# Likee share-page media URL fallback — 2026-12-22

## Finding

A separate public extraction path exists for genuine Likee share URLs. The archived `tailsjs/likee-api-wrapper` implementation does not call `videoApi/getVideoInfo` to resolve these URLs. Instead, it fetches the supplied Likee share page, reads the final script element in the HTML head, parses the embedded JSON payload, and returns its `video_url`. The wrapper's `download()` method then uses that server-hosted MP4 URL.

This is materially different from the canonical profile URL route already tested by this project. The wrapper's documented example uses a short URL of the form `https://l.likee.video/v/<token>`. It does not show how to derive that opaque token from a numeric post ID.

Evidence: archived wrapper source, `getVideoInfoURL` and `download` implementation (lines 2109–2184 in the GitHub-rendered source): https://github.com/tailsjs/likee-api-wrapper/blob/main/index.js

## Change made

The app's `Api.Video` model now retains a server-supplied `shareUrl`/`share_url` field. During playback resolution, if no direct `videoUrl` exists and the server supplied a non-empty share URL, the app tries the existing HTTPS-only Share resolver. If the share page exposes an MP4 URL, that server URL is used.

The app deliberately does not synthesize a short-link token from `postId`. There is no verified algorithm for doing so, and guessing one would create invalid URLs.

Commit: `dd6cff5ea0ac0b6dcd2dc03a4f710e6b673e1aa0`.

## Limits

- The old public fixture has an empty `shareUrl`; it does not demonstrate that current `getUserVideo` responses populate this field.
- The archived wrapper is from 2025 and is not proof that Likee's current share page still exposes the same head-script payload.
- This change is a fallback for server-issued share links only. It does not solve the case where both `videoUrl` and `shareUrl` are absent.
- The previous `getVideoInfo` endpoint error remains unresolved.
- Build/runtime validation for this exact commit is pending.

## Next technical target

Inspect the actual current profile response schema and the share URL field behavior. If Likee returns a real share URL, the fallback can be validated without reconstructing the opaque token. If it returns an empty value, the remaining viable path is the original internal PCS/YY media RPC, not fabricated share URLs.

No local-cache route is used or proposed.
