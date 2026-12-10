# Accounts

## Who owns what

| Account | Handle | Owner and login | Status |
|---|---|---|---|
| Instagram (business profile) | `@searchavo.ai` | Added to the maintainer's Meta account through Accounts Center, same login | **to validate**: not created |
| Facebook Page | searchavo.ai | The maintainer's personal Facebook profile is the Page admin | **proposed**: only if a tool logs in through Facebook Login, which needs a Page linked to the profile (see [tools.md](tools.md#what-meta-requires)) |
| LinkedIn, Bluesky, Mastodon, X, Threads | — | — | **proposed**: only when a post format in [content.md](content.md) has run on Instagram for a month |

If `searchavo.ai` is taken on Instagram, the fallbacks are `searchavo` and `searchavo.app`, in this order. The handle
is the same on every network where it is free.

## The address of the accounts

**proposed** `social@searchavo.ai` is the address of every social media account, so every confirmation code and
notification lands in one inbox and no account depends on a personal address. It is a forwarding address on the
domain, not a mailbox to pay for. It is not on the site: the contact address for users stays the one on the Privacy
page.

## One login: how it works

Instagram has no "Pages" like Facebook. A project on Instagram is its own profile, switched to a **Business**
account. It does not need its own password: Instagram can create a new account from an existing one, and both then
sit in the same **Accounts Center** with the same login. Meta then lets the maintainer:

- switch between the personal profile and `@searchavo.ai` in the Instagram app without logging out;
- manage the Facebook Page and the Instagram profile together in **Meta Business Suite** (business.facebook.com).

The web sign-up at instagram.com/accounts/emailsignup creates a separate Meta account with its own password. Do not
use it.

## Create the Instagram profile

Do this on the phone, in the Instagram app, logged in as the personal profile. It takes about three minutes. The
menu names are the ones of the app in English; Meta renames them from time to time.

1. Profile → tap the username at the top → **Add account** → **Create new account**.
2. Username: `searchavo.ai`.
3. When Instagram asks about login, choose to **use the existing login** and allow adding the new profile to the
   **Accounts Center**. Do not set a new password.
4. If asked for contact info, use the address of the accounts (above).
5. Settings → **Account type and tools** → **Switch to professional account** → **Business** (a project, not a
   person; Meta's API accepts both, see [tools.md](tools.md#what-meta-requires)). Category: **Website**.
6. Settings → **Accounts Center** → check that `searchavo.ai` is listed next to the personal profile.
7. If the Facebook Page exists: Meta Business Suite → Settings → **Instagram account** → **Connect account**.
8. Fill in the profile from [profiles.md](profiles.md): name, bio, link, category.
9. Upload the profile picture and create the highlights ([profiles.md](profiles.md#instagram-searchavoai)).

## Access and security

- Two-factor authentication is on for the personal Facebook and Instagram profiles that own the Page and the
  business profile, with an authenticator app, not SMS.
- The recovery codes are in the maintainer's password manager, never in this repository or in a chat.
- A helper gets access by name in Meta Business Suite, with the lowest role that does the job, and loses it when the
  work ends. Nobody gets the maintainer's login.
- A tool that publishes for the project gets its token through Meta's own login screen. The maintainer revokes it in
  Business Suite → Settings → **Business integrations** when the tool is no longer used.

## Before a profile goes public

- [ ] The link in the bio opens the live site, and the page it opens works on a phone.
- [ ] Name, bio, link and category match [profiles.md](profiles.md).
- [ ] The profile picture is the final file from [content.md](content.md#assets).
- [ ] Two-factor authentication is on for every owner profile.
- [ ] Three posts are ready, so the grid is not empty on the first visit.
