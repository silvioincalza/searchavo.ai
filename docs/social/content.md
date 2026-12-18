# Content

Everything here is **proposed** until the maintainer approves it.

## What a post may say

A post is held to the same rules as the product ([vision](../vision.md), goals).

| Rule | In a post |
|---|---|
| No invented dates, popularity or facts | A number on an image is read from the site on the day the post is made, with that date in the caption. No "trending", no "most popular" without a source that says so. |
| Every fact links to its evidence | A claim about a tool, a model or a paper names its source in the image or the caption, and the caption says where to find the resource page. |
| A quote proves that the source said it | A quote is copied word for word from the resource page, in quotation marks, with the source's name. It is never called true. |
| AI-written text is labelled | Text that the guide wrote is shown with its "AI-written" label, as on the site. A caption is written or rewritten by the maintainer. |
| The terms of every source | A post shows only what the source's terms allow to be shown again. When in doubt, the post shows the searchavo.ai page, not the source's own content. See [sources.md](../architecture/sources.md). |
| Nothing about users | No query of a real user, no account name, no report text. Example queries are the ones on the home page or made up for the post. |

A post asks for one thing: open the site and search.

## Formats

| Format | What it shows | Where the content comes from |
|---|---|---|
| **New this week** (carousel, up to 6 slides) | Resources that came into the catalog in the last 7 days: type, name, source, date | New in the catalog on the home page |
| **One question, three picks** (carousel) | A question to the guide, its picks, and for each the quote checked word for word | A real answer of the guide, copied as it is |
| **Coming up** (single image or story) | AI events of the next weeks with the dates their source states | Coming up on the home page |
| **How it works** (reel or carousel) | One thing the product does: the source status list, "not stated", a checked quote, saving a resource | A screen recording of the live site |
| **Built in the open** (single image) | A change that shipped, in one sentence, with the pull request number | The merged pull requests |

A screen recording or a screenshot is taken from the live site, in the light theme, at phone width, with no account
signed in.

## Assets

The sizes are the ones Instagram shows without cropping and are **to validate** with the first post of each kind.

| Asset | Size | Used for |
|---|---|---|
| Feed post, carousel slide | 1080 × 1350 (4:5) | Instagram feed |
| Story, reel cover, reel | 1080 × 1920 (9:16) | Instagram story and reel; keep text out of the top and bottom 250 px, where the app draws its own controls |
| Profile picture | 1080 × 1080, the mark inside the middle circle | Instagram and Facebook |
| Landscape | 1200 × 630 | Facebook, LinkedIn, link previews; the site's own preview image is `frontend/public/assets/og-3.png` |

The look is the design system ([frontend/design](../../frontend/design/README.md)): paper `bg`, ink text, the
saffron `accent` once per image, Geist for what a person reads and Geist Mono for machine facts (the logo, dates,
`[type]`, `$ searchavo` lines). The colour values are in `frontend/design/tokens.json`; an image uses those and no
other colour. Text on an image passes the same contrast as on the site.

The source files of the images (Penpot or SVG, see [tools.md](tools.md#make-the-images-and-videos)) and the exported
PNG and MP4 files stay outside this repository.

Every image gets an **alt text** in Instagram (Advanced settings → Write alt text): what the image shows and every
word written on it.

## Rhythm

| Day | What |
|---|---|
| Monday | **New this week** |
| Thursday | **One question, three picks** or **How it works**, in turn |
| When there is one | **Coming up**, as a story, the week before an event |
| When there is one | **Built in the open** |

Two feed posts a week, Monday and Thursday, are the plan; a story or a **Built in the open** image comes on top only
when there is one. A week with nothing true to say has no post.

## Caption templates

Square brackets are filled from the site on the day of the post.

### New this week

```
New in the catalog this week.

[type] [name], from [source], [date as the source states it]
[type] [name], from [source], [date as the source states it]
[type] [name], from [source], [date as the source states it]

Read from searchavo.ai on [day month year]. Each one has its page with the source behind every fact.

Search them at searchavo.ai (link in bio).

#ai #aitools #opensource #mcp
```

### One question, three picks

```
"[the question, as it was asked]"

The guide answers only from the results it retrieved. For each pick it shows the sentence it relies on, checked word for word in the source.

1. [name]: "[quote]" ([source])
2. [name]: "[quote]" ([source])
3. [name]: "[quote]" ([source])

A quote proves that the source said it, not that it is true. Ask your own question at searchavo.ai (link in bio).

#ai #aitools #llm #opensource
```

### How it works

```
[What the screen shows, in one sentence.]

[Why it is built this way, in one or two sentences.]

Try it at searchavo.ai (link in bio). The code is open, Apache-2.0.

#ai #search #opensource
```

### Coming up

```
Coming up: [event], [dates as the source states them], [place].

Source: [source]. More AI events at searchavo.ai/events.
```

## Checklist before a post goes out

- [ ] Every number, date and name on the image and in the caption was read from the site or its source today.
- [ ] Every quote is word for word, in quotation marks, with its source.
- [ ] No "best", "most popular", "verified" or "trending" without a source that says so ([profiles.md](profiles.md#words-to-keep-and-words-to-avoid)).
- [ ] No query, name or text of a real user.
- [ ] The image has the size in [Assets](#assets), the colours of the design system and an alt text.
- [ ] The link in the bio opens the live site on a phone.
- [ ] The maintainer approved the text and the image.

## Comments and messages

- A question gets an answer within two working days, in plain words, with a link when one helps.
- A report of wrong information about a resource goes through **Report** on the resource page (UC-009), so it
  reaches the review queue. The reply says so and gives the link.
- A request to list a resource gets the answer that the Scout collects the catalog from the disclosed sources and
  that some kinds wait for a person's review, with a link to the Sources page.
- Spam and insults are hidden, not answered.

## What to watch

Instagram shows reach, follows and profile visits per post under **Insights**, in the app and in Meta Business
Suite. Once a month the maintainer notes which format brought the most profile visits and drops the one that brought
the fewest. A post adds no tracking of its own ([README](README.md#rules-that-never-change)); what the site itself
measures after consent is in [ADR 0042](../architecture/decisions/ADR-0042-monetisation.md).
