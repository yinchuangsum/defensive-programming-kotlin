# Context: Defensive Programming — Kotlin

## What This Is

An agent skill that encodes [Tiger Style](https://github.com/tigerbeetle/tigerbeetle/blob/main/docs/TIGER_STYLE.md) defensive programming principles adapted for Kotlin.

## The Four Categories

1. **Assertions** — use `require()` for preconditions, `check()` for invariants, `assert()` for internal consistency. Leverage Kotlin contracts for compiler-assisted checking. Min 2 assertions per function. Pair assertions.

2. **Readability** — 70-line function limit, camelCase, no abbreviations, units in variable names, split compound conditions, state invariants positively, variables at smallest scope, comments say why.

3. **Error Handling** — use sealed class Result types over exceptions. `runCatching` for predictable error handling. Explicit error hierarchies (sealed classes). Crash on programmer errors, handle operational errors.

4. **Exhaustiveness** — use `sealed class` + `when` expressions. Kotlin's `when` is exhaustive on sealed types when no `else` branch. Use `Nothing` type for unreachable code.

## Language-Specific Conventions

- **camelCase** for variables and functions
- **PascalCase** for classes, objects, annotations
- Leverage Kotlin's type system (nullable types, sealed classes, inline classes)
- Detekt/ktlint can enforce some patterns (but this skill provides principles)

## Decisions Made

- snake_case not enforced — Kotlin convention is camelCase
- "Strict Determinism" excluded
- Principles for agent during writing/review, not tooling-enforced

## Canonical Reference

- [TIGER_STYLE.md](https://github.com/tigerbeetle/tigerbeetle/blob/main/docs/TIGER_STYLE.md)
