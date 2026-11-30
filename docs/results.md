# Demo run results

Track every AI-assisted run against the issues in [`docs/issues`](issues), so we can compare
models, hardware and tools. This file lives on `main` only and is **not** part of the
`baseline` tag, so the assistant never sees it during a run.

## How to do a run

1. `scripts/reset.sh run/<issue>-<who>-<model>`, e.g. `run/01-derek-qwen3.6-35b`
2. Measure the speed of your setup once (see below) and add it to **Setups** if it isn't there yet.
3. Paste the issue text as the first prompt. Don't add hints.
4. Time-box: stop after **60 minutes** of wall-clock time, whatever the state.
5. Review, build and test as you would a colleague's PR. Commit the AI's work and your own fixes as
   **separate commits**, so we can count the lines you had to change.
6. Push the branch. Derek runs the hidden golden tests on it and fills in the *Golden* column.
7. Add a row to **Runs**.

## Measuring speed (same way for everyone)

Speed depends heavily on how full the context is, so measure with a fixed prompt rather than
taking the number from a random moment in the run:

- Prompt: the full contents of `backend/src/main/java/nl/pancompany/meterkast/web/MeterController.java`
  followed by *"Explain what this class does and list three improvements."*
- **Ollama:** `ollama run <model> --verbose` → *prompt eval rate* = prefill tok/s, *eval rate* = generation tok/s
- **LM Studio:** tok/s and time-to-first-token in the chat stats
- **llama.cpp:** `llama-bench -m <model.gguf> -p 4096 -n 256`
- **vLLM / OpenShift AI:** the Grafana dashboard of the quickstart, or the `/metrics` endpoint

Take the median of three tries.

## Setups

| ID | Who | Hardware (chip / GPU) | Memory (VRAM / unified) | Runtime | Model | Quant | Context | Prefill tok/s | Gen tok/s | Offline? |
|---|---|---|---|---|---|---|---|---|---|---|
| S1 | | | | | | | | | | |

## Runs

| Date | Issue | Setup | Tool + version | Duration (min) | Human active (min) | Prompts | Tokens in/out | Build+tests | Golden | Lines changed by human | Verdict | Failure mode | Branch |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| | | | | | | | | | | | | | |

**Column guide**
- **Build+tests:** ✅ when `mvn verify` / `npm run build` + `npm run test:ci` are green on the branch.
- **Golden:** ✅ / ❌ / n/a, filled in by Derek after grading.
- **Lines changed by human:** additions + deletions in your own commits on top of the AI's work (`git diff --shortstat`).
- **Verdict:** `merged` (would approve as is), `partial` (useful but needed real rework), `failed`.
- **Failure mode** (if any): `invented-api`, `wrong-fix`, `missed-root-cause`, `context-overflow`,
  `loop`, `gave-up`, `broke-build`, `other` + one short note.
