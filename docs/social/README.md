# Social media

How searchavo.ai shows up on social media: the accounts, the profile texts, the content and the tools that publish
it. Instagram comes first. The tools are open source wherever one does the job.

| File | What it covers |
|---|---|
| [accounts.md](accounts.md) | Which accounts exist, who owns them, how one Meta login covers them, and the setup of the Instagram profile step by step |
| [profiles.md](profiles.md) | Name, username, bio, category, link, picture and highlights of every profile |
| [content.md](content.md) | What a post may say, the post formats, the image sizes, the weekly rhythm, the caption templates and the checklist before a post goes out |
| [tools.md](tools.md) | The open-source tools that make, schedule, publish and measure the posts, what Meta requires of them, and where they run |

## Status

Each line below, and each choice in the other pages, carries one of three marks:

- **confirmed**: it exists or is decided.
- **proposed**: a suggestion that waits for the maintainer's decision.
- **to validate**: a fact that nobody has checked yet.

| What | Status |
|---|---|
| Instagram profile | **to validate**: not created. The steps are in [accounts.md](accounts.md#create-the-instagram-profile) |
| Username `searchavo.ai` | **to validate**: check that it is free in the app when the profile is created |
| A role address for the accounts | **proposed**: `social@searchavo.ai`, see [accounts.md](accounts.md#the-address-of-the-accounts) |
| Profile texts, post formats and rhythm | **proposed**: [profiles.md](profiles.md), [content.md](content.md) |
| Scheduling tool | **proposed**: [tools.md](tools.md#recommendation) |

## Rules that never change

- One login: every profile hangs off the maintainer's own Meta account through Accounts Center. No shared password.
- A post follows the product: no invented number, date or popularity, and every claim about a resource links to the
  page that shows its source ([vision](../vision.md), goals).
- The maintainer approves every post, text and image, before it is scheduled.
- No access token, password, app secret or recovery code goes into this repository. The secrets of a self-hosted
  tool live in OpenBao, like every other secret.
- A post adds no tracking of its own: no tracking parameter on a link, no pixel, no short link. What the site
  measures, and only after consent, is in [ADR 0042](../architecture/decisions/ADR-0042-monetisation.md) and on the
  [Privacy page](../../frontend/src/i18n/locales/en.legal.json).
