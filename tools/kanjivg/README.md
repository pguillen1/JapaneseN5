# KanjiVG resources

This directory contains the standard, non-variant KanjiVG SVG files used by
the application. The current files are from the fixed official release
`r20250422`, commit `84a317ec30c3c799aa92064bc00a29011b8d14a7`.

KanjiVG is copyright Ulrich Apel and is licensed under Creative Commons
Attribution-Share Alike 3.0. The original SVG attribution headers and the full
license text are preserved in this directory. The generated SVG diagrams and
sampled Kotlin stroke geometry are adaptations and are distributed under the
same license terms. See [COPYING](COPYING) and the [KanjiVG site](https://kanjivg.tagaini.net/).

## Add KanjiVG source files

Download the `kanjivg-YYYYMMDD-main.zip` release from KanjiVG. This archive
contains the standard, non-variant SVG files required by this project.

Copy the SVG files for the kanji used by the application directly into
`tools/kanjivg/source/`. The filename must retain KanjiVG's Unicode code point
format, such as `04e00.svg` for `一`.

The generator processes every SVG in `source/`. To add more kanji, manually
download their standard KanjiVG SVG files, add them to `source/`, and run the
generator again.

## Generate resources

Install the development-only tools:

```sh
python3 -m pip install svgpathtools
```

Install [Inkscape](https://inkscape.org/) and ensure that its executable is on
your `PATH`.

From the repository root, run:

```sh
python3 tools/kanjivg/generate.py
```

The script reads every SVG in `source/`, writes plain SVG stroke-order diagrams
into the web resources, and writes normalized sampled stroke trajectories into
`sharedLogic`. It samples the actual SVG paths, including Bézier curves, and
keeps stroke order and direction. Generated files are committed so normal
application builds do not need Python, these libraries, or network access.
