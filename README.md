# Simple Akka SDK OpenAI Example

Minimal single-file demo of calling OpenAI using Akka SDK's built-in OpenAI integration.

## Setup

Set your OpenAI API key:
```bash
export OPENAI_API_KEY=your-key-here
```

## Run

```bash
mvn compile exec:java
```

## Test

```bash
curl -X POST http://localhost:9000/copilot/ask \
  -H "Content-Type: application/json" \
  -d '{"prompt": "Explain the honey bee waggle dance"}'
```

## Implementation

Single file: `SimpleCopilot.java`
- Extends Akka SDK `Agent` with `ModelProvider.openAi()`
- Invokes agent method `ask()` with prompt
- Returns OpenAI response via `thenReply()`
