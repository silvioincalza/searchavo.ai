# Tools

The tools that make, schedule, publish and measure the posts. Open source wherever one does the job. Every licence,
limit and requirement below was read from the linked source on 10 December 2026. Nothing here is installed: each
choice is **proposed** until the maintainer approves it.

## Recommendation

| Job | Tool | Licence | Why |
|---|---|---|---|
| Schedule and publish | **Postiz**, self-hosted | AGPL-3.0 | The only actively maintained open-source scheduler found that publishes to Instagram in its free edition, and to LinkedIn, X, Bluesky, Mastodon and Threads from the same calendar. |
| Make the images | **Penpot** | MPL-2.0 | Design files in the browser, with components for the post templates and the design tokens as colours. |
| Edit video and screen recordings | **Shotcut** | GPL-3.0 | Cuts a screen recording to 9:16 for a reel. |
| Measure | Instagram **Insights** | not open source | The numbers of a post exist only at Meta. A post adds no tracking of its own ([README](README.md#rules-that-never-change)). |

Postiz has two drawbacks. Its security record: 32 published security advisories, 8 of them critical and 12 high
([advisories](https://github.com/gitroomhq/postiz-app/security/advisories)), among them an unauthenticated file
read through its uploads path and an account takeover through social sign-in. Whoever runs it installs every
release at once, keeps its login off the internet, and counts on the tokens in its database being the prize. And
its weight: nine containers, because it schedules through Temporal (below). What would
change the choice: TryPost growing up (same job with three containers), or the profile staying on Instagram alone
with two posts a week, where scheduling in the Instagram app itself is enough and no server is needed.

Before the first self-hosted tool is installed, the choice is an ADR (`/adr`), with its cost in
[costs.md](../architecture/costs.md) and the advisories of the release it installs read on that day.

## Schedule and publish

| Tool | Licence | Instagram in the free self-hosted edition | Other networks | What it runs on | Activity |
|---|---|---|---|---|---|
| [Postiz](https://github.com/gitroomhq/postiz-app) | [AGPL-3.0](https://github.com/gitroomhq/postiz-app/blob/main/LICENSE) | Yes: image, carousel, reel, image and video story; no link sticker on a story ([docs](https://docs.postiz.com/providers/instagram)) | LinkedIn, X, Bluesky, Mastodon, Threads, Facebook, YouTube and more | 9 containers: the app, PostgreSQL, Redis, Spotlight, and Temporal with its own PostgreSQL, Elasticsearch, admin tools and UI ([compose](https://github.com/gitroomhq/postiz-docker-compose)); tested by its authors on 2 GB RAM and 2 vCPU ([docs](https://docs.postiz.com/installation/docker-compose)) | v2.26.2 on 7 Dec 2026 |
| [TryPost](https://github.com/trypostit/trypost) | [AGPL-3.0](https://github.com/trypostit/trypost/blob/main/LICENSE.md) | Yes, by its README; which formats is **to validate** | LinkedIn, X, Threads, Bluesky, Mastodon, Facebook and more | A Laravel app, PostgreSQL, Redis; the production compose file is **to validate** | v2.1.0 on 19 Nov 2026; a young project |
| [Mixpost Lite](https://github.com/inovector/mixpost) | [MIT](https://github.com/inovector/mixpost/blob/main/LICENSE.md) | No: "Lite package does not support this social platform" ([docs](https://docs.mixpost.app/services/social/instagram/)). Instagram needs the paid, closed Pro edition ([pricing](https://mixpost.app/pricing)) | Facebook Page, Mastodon, X | The app, MySQL, Redis | 2.6.0 on 16 Mar 2026, no commit since |
| [Socioboard 5.0](https://github.com/socioboard/Socioboard-5.0) | GPL-3.0 text with additions | **to validate** | **to validate** | **to validate** | Last release in 2019: not maintained |
| [n8n](https://github.com/n8n-io/n8n) | [Sustainable Use License](https://github.com/n8n-io/n8n/blob/master/LICENSE.md): source available, not open source | No Instagram node; only hand-built calls to Meta's API | LinkedIn, X | not checked | active |

## What Meta requires

Any tool that publishes to Instagram goes through Meta's API, with the same conditions
([Instagram Platform overview](https://developers.facebook.com/docs/instagram-platform/overview),
[content publishing](https://developers.facebook.com/docs/instagram-platform/content-publishing)):

- The profile is a **professional account**, Business or Creator.
- A **Meta developer app** that the maintainer owns, with the tool's redirect address configured.
- Two ways to log in, and the tool decides which it offers:

| Login | Facebook Page | Permissions |
|---|---|---|
| Instagram Login | not needed | `instagram_business_basic`, `instagram_business_content_publish` |
| Facebook Login | needed, linked to the profile, and the person who connects can manage it | `instagram_basic`, `instagram_content_publish`, `pages_read_engagement` |

- **No app review** for an app that serves only an account its owner manages: Meta's Standard Access is enough.
  App review and business verification are for publishing to other people's accounts.
- In development mode only people with a role on the app can use it; Postiz adds a stand-alone profile as an
  Instagram Tester. **to validate** with one test post: that a post published by an app in development mode is public.
- Images are **JPEG** and must sit on a **public URL** at the moment of publishing, so the tool's media storage is
  reachable from the internet even when its login is not. The most items in a carousel is **to validate** on Meta's
page before a carousel is planned.
- Meta states two limits for posts through the API in 24 hours, 100 in one place and 50 in another
  ([limit reference](https://developers.facebook.com/docs/instagram-platform/instagram-graph-api/reference/ig-user/content_publishing_limit)).
  Two posts a week are far below both.

## Set up Postiz

1. Create the app at developers.facebook.com/apps with the maintainer's login. Contact: the address of the accounts
   ([accounts.md](accounts.md#the-address-of-the-accounts)).
2. Add the Instagram product and the redirect address, as in the
   [Postiz Instagram guide](https://docs.postiz.com/providers/instagram), which has the exact paths.
3. Deploy Postiz (below). The app ID and the app secret go into its environment from the secret store.
4. In Postiz: Add channel → Instagram → pick `@searchavo.ai`. Each further network needs its own developer app.
5. Schedule one test post, check it in the app, delete it.
6. When Postiz is no longer used: revoke its access in Meta ([accounts.md](accounts.md#access-and-security)) and
   delete the developer app.

## Where it runs

| Option | Effort | Trade-off |
|---|---|---|
| Docker Compose on one small machine | lowest | One more machine to patch and back up, outside the cluster's secret store and backups |
| The Kubernetes cluster, in its own namespace | medium | Fits the Helm, OpenBao and backup setup; nine more containers next to the product |

Wherever it runs:

- It is not part of the product: its own namespace, its own database, no access to the product's data, never in the
  searchavo chart.
- The login is reachable only over the VPN, like the back office. Only the media files are public. **to validate**:
  Postiz serves both from one app, and its uploads path is where its worst advisory was, so the split is proven on
  staging before a token is stored.
- The Meta app secret, the database password and Postiz's own secrets live in OpenBao, with the `SA_` prefix where
  the project names them.
- PostgreSQL is backed up daily: the tokens and the post history live there.
- Servers in the EU, like the rest.

## Make the images and videos

| Tool | Licence | Used for |
|---|---|---|
| [Penpot](https://github.com/penpot/penpot) | [MPL-2.0](https://github.com/penpot/penpot/blob/develop/LICENSE) | Post and carousel templates, story covers, the profile picture |
| [Inkscape](https://gitlab.com/inkscape/inkscape) | [GPL](https://gitlab.com/inkscape/inkscape/-/raw/master/COPYING) (2.0 or later for most of the source) | SVG work on the logo mark |
| [GIMP](https://gitlab.gnome.org/GNOME/gimp) | [GPL-3.0](https://gitlab.gnome.org/GNOME/gimp/-/raw/master/COPYING) | Cropping screenshots, export to JPEG |
| [Shotcut](https://github.com/mltframework/shotcut) | [GPL-3.0](https://github.com/mltframework/shotcut/blob/master/COPYING) | Cutting screen recordings to a reel |

The fonts of the design system, Geist and Geist Mono, are installed on the machine that makes the images. The sizes
are in [content.md](content.md#assets).

## Plan the content

The calendar is the scheduler's own: Postiz shows every planned post by day and network, with a preview. A post idea
that is not yet a draft is a line in the maintainer's notes, not an issue: the backlog is for the product.

## Around the profile

Not needed for the start. Listed so the choice is made once.

| Job | Tool | Licence | Note |
|---|---|---|---|
| A page of links behind the bio | [LittleLink](https://github.com/sethcottle/littlelink), [LinkStack](https://github.com/LinkStackOrg/LinkStack) | MIT, AGPL-3.0 | Not needed: the bio links to the site, which is one page with one box. |
| Short links | [Shlink](https://github.com/shlinkio/shlink), [Kutt](https://github.com/thedevs-network/kutt), [YOURLS](https://github.com/YOURLS/YOURLS) | MIT | Not used: a short link counts clicks, which is tracking of its own ([README](README.md#rules-that-never-change)). |
| Web analytics | [Plausible CE](https://github.com/plausible/analytics), [Umami](https://github.com/umami-software/umami) | AGPL-3.0, MIT | Not a social media choice: what the site measures is decided in [ADR 0042](../architecture/decisions/ADR-0042-monetisation.md). |
| Following sources | [FreshRSS](https://github.com/FreshRSS/FreshRSS) | AGPL-3.0 | Not needed: the catalog's own New in the catalog list is the feed. |

## Not covered by any open-source tool

- **Creating the profile** and switching it to Business: in the Instagram app ([accounts.md](accounts.md)).
- **Insights**: only Meta has the numbers; a scheduler shows what Meta's API gives it.
- **Comments and messages**: answered in the Instagram app ([content.md](content.md#comments-and-messages)).
- **Music on a reel** and **link stickers on a story**: added in the Instagram app.
