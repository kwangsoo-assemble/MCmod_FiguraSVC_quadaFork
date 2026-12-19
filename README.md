# MCmod_FiguraSVC_quadaFork

A fork of the Figura add-on [FiguraSVC](https://github.com/KnownSH/FiguraSVC), which connects Simple Voice Chat to Figura avatars.
It is a single Fabric build against the Figura fork [MCmod_Figura_quadaFork](https://github.com/kwangsoo-assemble/MCmod_Figura_quadaFork).
It fixes errors caused by the voice chat thread running avatar Lua at the same time as the render thread.
It is an unofficial fork and is not affiliated with the original author.
Made with AI tools.

## At a glance

| | 26.4.1 (`main`) | 1.21.8 ([`1.21.8`](https://github.com/kwangsoo-assemble/MCmod_FiguraSVC_quadaFork/tree/1.21.8) branch) |
|---|---|---|
| Version | `2.0.0.3+26.4.1` | `2.0.0.2` |
| Minecraft | 26.4.1, Fabric | 1.21.8, Fabric |
| Figura fork | MCmod_Figura_quadaFork `main` | MCmod_Figura_quadaFork `0.1.6.4+1.21.8` |
| Requires | Simple Voice Chat `2.6.27+26.4` | Simple Voice Chat API `2.6.0`, Fabric Loader 0.16+ |
| Java | 25 | 21 |

The Figura fork is not on the official Maven.
Downloads are on the [Releases](https://github.com/kwangsoo-assemble/MCmod_FiguraSVC_quadaFork/releases) page.
Before you report a problem upstream, make sure this fork does not cause it.

## What it does

- `events.MICROPHONE(name, pcm)` runs on a player's avatar when that player's voice arrives.
- `events.HOST_MICROPHONE(pcm)` runs on your avatar when you speak, and its result changes your voice.
- `events["svc.microphone"](pcm)` is kept as the legacy name.
- `svc.amplify(pcm, n)` amplifies PCM from Lua.
- `svc:getLevel(pcm)` and `svc:smoothing(level, sensitivity)` give the voice level (26.4.1 build).
- The voice thread no longer runs avatar Lua at the same time as the render thread.
  This fixes `vm error` on `require` lines.

## More

The [wiki](https://github.com/kwangsoo-assemble/MCmod_FiguraSVC_quadaFork/wiki) has the details.

- [Lua API](https://github.com/kwangsoo-assemble/MCmod_FiguraSVC_quadaFork/wiki/Lua-API): events, threads and the voice level
- [Voice thread fix](https://github.com/kwangsoo-assemble/MCmod_FiguraSVC_quadaFork/wiki/Voice-thread-fix): the symptoms, the cause and the fixes
- [Builds](https://github.com/kwangsoo-assemble/MCmod_FiguraSVC_quadaFork/wiki/Builds): the two builds and how to build them
- [History](https://github.com/kwangsoo-assemble/MCmod_FiguraSVC_quadaFork/wiki/History)

## License

LGPL-2.1, the same as upstream (`LICENSE`).
The upstream README is kept as `README.upstream.md`.
