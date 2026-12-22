# Apify fallback for Likee Share links

Likee Viewer 0.6.4 includes an optional fallback for public Likee Share URLs.

## Flow

1. Paste a Likee URL into the main search field. The app opens the player and first tries the built-in Share-page resolver.
2. If the page does not expose a playable MP4, the app offers an optional Apify lookup.
3. Enter an Apify API token only if you choose to use this fallback. The token is sent in the HTTPS `Authorization: Bearer` header to `api.apify.com`; it is not placed in the URL, saved to preferences, or written to diagnostics.
4. The app calls Actor `lagenuina_agency/likee-scraper` with `maxItems: 1` and reads `videoUrl` (or `downloadUrl`) from the dataset response.
5. The app accepts only HTTPS MP4 URLs hosted on `video.like.video` or its subdomains.

## Important limits

- Use the actual short Share URL copied from Likee (Video → Share → Copy link), typically `likee.video/v/...` or `l.likee.video/v/...`. A profile-feed row or bare numeric post ID is not equivalent.
- The Actor may return no MP4 when Likee does not publish one. The app does not manufacture URLs.
- Apify charges according to its current plan and Actor pricing. The user must authorize and provide their own token.
- This is an optional online fallback. It does not replace the existing profile-feed API.
- API tokens are sensitive. Enter only a token from your own Apify account and do not share screenshots containing it.

Actor documentation: https://apify.com/lagenuina_agency/likee-scraper
