package com.pradeepl.agentic.copilot;

import akka.javasdk.ServiceSetup;
import akka.javasdk.annotations.Setup;

@Setup
public class Bootstrap implements ServiceSetup {
  
  @Override
  public void onStartup() {
    if (System.getenv("OPENAI_API_KEY") == null) {
      throw new IllegalStateException("OPENAI_API_KEY environment variable must be set");
    }
  }
}
