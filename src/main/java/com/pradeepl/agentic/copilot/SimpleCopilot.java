package com.pradeepl.agentic.copilot;

import akka.javasdk.agent.Agent;
import akka.javasdk.annotations.Component;

@Component(id="simple-copilot")
public class SimpleCopilot extends Agent {

  public Effect<String> ask(String prompt) {
    return effects()
      .systemMessage("You are a helpful AI assistant.")
      .userMessage(prompt)
      .thenReply();
  }
}
