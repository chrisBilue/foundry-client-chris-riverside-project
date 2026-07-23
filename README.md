# foundry-client-chris-riverside

Bilue Foundry client project, scaffolded by `foundry init` (foundry-core v0.1.0).

This repo is the `project/` half of a local Foundry workspace. It references
its core and mould dependencies by URL + pinned commit (`foundry.json` +
`foundry.lock.json`) — their source never lives here. To rebuild the full
workspace on another machine: `foundry init --attach <this repo's URL>`.

| Path | What it is |
|---|---|
| `foundry.json` | Desired state: pinned core + mould versions and wired skills |
| `foundry.lock.json` | Resolved commits + repo URLs for every dependency |
| `inputs/` | Client-supplied reference material (codebases, screenshots, API traffic, designs) |
| `outputs/<platform>/` | Build outputs, one directory per target platform |
| `foundry/` | Runtime state + agent memory |
| `requirements/` | Requirement nodes |
| `quality/` | Quality gate evidence |
| `.foundry/` | Requirements workspace (`rkb/` + `specs/`) — owned by the Core requirements pipeline; do not hand-edit |

> Private — contains client engagement material. Not for distribution.
