# Defensive Programming — Kotlin

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
[![Agent Skills](https://img.shields.io/badge/Agent%20Skills-Standard-green)](https://agentskills.io)

**Tiger Style defensive programming for Kotlin.**

Inspired by [Tiger Style](https://github.com/tigerbeetle/tigerbeetle/blob/main/docs/TIGER_STYLE.md).

## Install

```bash
npx skills add yinchuangsum/defensive-programming-kotlin
```

Then tell your agent: "review this code using defensive programming principles" or "add assertions to this function."

## The Four Categories

1. **Assertions** — `require`/`check`/`assert`, Kotlin contracts, pair assertions
2. **Readability** — 70-line functions, camelCase, positive invariants, split compound conditions
3. **Error Handling** — sealed Result types, `runCatching`, crash on programmer errors
4. **Exhaustiveness** — `sealed class` + `when`, no `else` branch

## License

MIT
