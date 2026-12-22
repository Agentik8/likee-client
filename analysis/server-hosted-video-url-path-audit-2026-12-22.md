# Server-hosted Likee video URL path audit — 2026-12-22

## Executive finding

The available evidence points to a server-side limitation in Likee's public REST path, not a missing MP4 field name alone.

The current client has these observed results:

- `videoApi/getUserVideo`: returns profile video metadata, but the tested response has `videoUrl: null`.
- `videoApi/getVideoInfo`: tested with a post ID; returns Likee error code `52010` (`system busy`).
- `videoApi/getSquareVideos`: tested; also returns `52010`.
- `RecommendApi/getProducerList`: succeeds, but provides author/profile data rather than a playable media URL.
- Public video HTML page: tested with iPhone and Android user agents; generic unavailable page and no extractable MP4.

The app's current resolver already tries the detail endpoint and both public HTML variants. Therefore adding more aliases for `videoUrl` cannot fix the confirmed null/error responses.

## Independent corroboration

The public `yt-dlp` Likee extractor uses `getUserVideo` to enumerate post IDs, then delegates each post to the video-page extractor. Its current source does not establish a second public API route that reliably returns MP4 URLs.

A third-party Apify Likee scraper page, last modified around October 2026 and describing tests on 2026-09-20, reports that the public website JSON API still returns metadata but no playable `videoUrl`; it specifically says `getVideoInfo` returns an error for every tested video. This is independent community evidence, not an official Likee statement and not a substitute for testing the target account.

Historical evidence must be kept separate: the 2021 `likee.cr` fixtures contain working `videoUrl` and `download_url` values from old `getUserVideo` responses. They prove that these fields existed historically; they do not prove that the current service still populates them.

## Newly added parser coverage

The REST list parser previously inspected only top-level fields:

- `videoUrl`, `video_url`
- `videoWaterUrl`, `video_water_url`
- `videoNoWaterUrl`, `video_no_water_url`
- `playUrl`, `play_url`

The parser now also checks `downloadUrl` and `download_url`, and recursively checks nested objects for the same known media fields. This is a safe compatibility improvement for any response shape that actually includes a media URL.

It does not fabricate a URL and does not synthesize CDN paths from a post ID. If Likee omits the media field or returns `null`, the parser still returns no playable URL.

Commit: `cd3fff5a42779f7911d38eb7909a794a893d5b8e`.

## Candidate routes found in older public wrappers

An archived community wrapper documents these public routes:

- `videoApi/getEventVideo`
- `videoApi/getMusicVideo`
- `searchApi/searchVideo`
- `official_website/WebView/getProfileDetail`
- `official_website/WebView/getTopicDetail`

The wrapper documents them as discovery/metadata methods, not as a guaranteed media-URL resolver. No current evidence shows that they return playable URLs when `getUserVideo` omits them. The old wrapper also demonstrates that a Likee short share page can embed a `video_url` value in a head script, but the short share URL/hash is not derivable from a numeric post ID based on the checked evidence.

These routes should not be wired as a guessed fallback until an actual current response demonstrates a server-hosted MP4 URL.

## Decision

The public REST-only route has not yielded a server-hosted video URL under the tested conditions. The next technically credible route remains the original app's internal media RPC path, `PCS_KKBatchGetVideoPost`, whose response model contains `VideoPost.videoUrl`. That requires restoring its YY/PCS transport/session context and the signing/session dependencies; it is not equivalent to adding another public REST path.

No local-cache route is considered here.

## Status

- Current REST endpoint behavior: observed in the project diagnostics.
- Expanded nested-field parser: committed; CI build pending.
- Independent public evidence of current REST URL omission: found, community source, not official.
- Working current public REST MP4 route: not identified.
- Original internal PCS media RPC: protocol identified, transport not restored.
- Runtime verification of the new parser against a live current Likee response: not performed.


## Share-link route correction — 2026-12-22

A fresh review of current third-party Likee scraper documentation distinguishes creator-feed records from Share-link records. Creator feeds provide metadata/post IDs but do not include Share URLs or direct video files; Share-link inputs can expose a direct MP4. This is consistent across multiple independent scraper descriptions, but remains third-party evidence rather than an official Likee contract. The repository already supports pasting a Likee URL into the main input: `MainActivity.search()` passes it to `PlayerActivity` as `shareUrl`, and the player calls `Api.resolveInputUrl()` / `Api.resolveShareUrl()`. The attempted extra `shareUrl` property on profile-feed records was therefore unsupported by the observed schema and was removed in commit `9cc4e92a51f282df63b483a587b16b6da921fd16`. See [corrected Share-link audit](share-url-server-media-fallback-2026-12-22.md).

The full authentication DEX export workflow also completed successfully. Its inventory confirms that the concrete `ktd`, `s23`, `vbs`, and `mba` bridge definitions are absent from both checked-in DEX archives, despite many UI call sites. This leaves the original internal PCS/YY media RPC as the most promising automatic profile-playback path, but its transport/service bootstrap remains a hard blocker. See [PCS/LBS bridge boundary audit](pcs-lbs-binder-bridge-boundary-2026-12-22.md).


## Build and full-APK investigation update — 2026-12-22

The standalone app build completed successfully on commit `71dce2a5010fbcc62c9dae235fbcf2ac82a7c89c` (GitHub Actions run `50962989869`). This is a build/package check only; it does not demonstrate a playable video URL or a working internal RPC.

The next source audit now downloads and SHA-256-verifies the original Likee 5.52.1 APK from the repository release, decodes its real manifest and all APK DEX files, then searches the full decompilation for YY service/Binder and PCS transport implementations. Workflow run `50963053201` has passed download/hash verification and is currently in APK decode; manifest and SDK inventory results are pending. This supersedes relying only on the two checked-in DEX archives for a negative conclusion about missing bridge classes.


## Audit pipeline correction — 2026-12-22

The full-APK trace workflow originally had read-only repository permissions despite a step that commits the generated inventory. This was corrected to `contents: write` in commit `d6987414a326b1b78f009a9572ab175c7b7d5dba`. The corrected trace run is queued as `50963431526`; it will re-download and verify the reference APK, decode it, and then export the manifest and YY/PCS inventory. The earlier run `50963053201` has not completed its decode step and is not considered evidence either way.


## Runtime confirmation — 15:54, Android 15 / realme RMX5303 / ru_RU

A further Likee Viewer 0.4 diagnostic session reproduces the same behavior with the persisted installation device ID `8e0cd55e90cef502` and guest UID `1`:

- `getSquareVideos`: HTTP 200, API code `52010`, message `system busy`, on all three attempts.
- `getProducerList?type=0&country=RU`: HTTP 200, API code `0`; popular creator metadata is returned.
- `getUserVideo`: HTTP 200, API code `0`; 28–30 video records are returned, but the sampled first record has `videoUrl: null`.
- `getVideoInfo` for post `7722027788099168323`: HTTP 200, API code `52010` on repeated attempts.

This is another reproduction, not a new route or a successful media resolution. It further rules out the hypothesis that replacing the hard-coded device ID alone would restore the public REST media response. No server-hosted video URL was present in this session. The public REST resolver remains blocked; the internal media RPC path is still unverified and is not implemented in the viewer.


## Separate authenticated-session bug found during follow-up review

The feed activity called `Session.restore(this)` and then unconditionally called `Api.session(Session.uid(this), null, Session.device(this))`. In an authenticated installation this overwrote the just-restored API token with `null`. The call is now restricted to guest mode (`Session.uid(this) == null`), preserving the restored token for logged-in sessions while still initializing the stable installation ID for guests.

Fix commit: `9609dcf440433f8ea481a87ad6cc50c1b631ba44`.

Scope: this corrects authenticated REST session handling in FeedActivity. It does **not** explain or resolve the guest-mode `52010` / null-`videoUrl` behavior in the supplied logs, and it does not provide a new media URL source. CI build validation is pending.
