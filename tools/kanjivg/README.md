# KanjiVG resources

This directory contains the ten standard, non-variant KanjiVG SVG files used
by the current `KanjiData` set. They are from the fixed official release
`r20250422`, commit `84a317ec30c3c799aa92064bc00a29011b8d14a7`.

KanjiVG is copyright Ulrich Apel and is licensed under Creative Commons
Attribution-Share Alike 3.0. The original SVG attribution headers and the full
license text are preserved in this directory. The generated PNG diagrams and
sampled Kotlin stroke geometry are adaptations and are distributed under the
same license terms. See [COPYING](COPYING) and the [KanjiVG site](https://kanjivg.tagaini.net/).

## Regenerate resources

Install the development-only tools:

```sh
python3 -m pip install cairosvg svgpathtools
```

From the repository root, pass the characters in `KanjiData` order:

```sh
python3 tools/kanjivg/generate.py --characters 一二三日月年山川木火
```

The script reads only `source/`, writes 512×512 transparent PNGs into the
web resources, and writes normalized sampled stroke trajectories into
`sharedLogic`. It samples the actual SVG paths, including Bézier curves, and
keeps stroke order and direction. Generated files are committed so normal
application builds do not need Python, these libraries, or network access.
