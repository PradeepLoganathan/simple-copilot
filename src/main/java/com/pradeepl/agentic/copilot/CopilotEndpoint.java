package com.pradeepl.agentic.copilot;

import akka.javasdk.annotations.Acl;
import akka.javasdk.annotations.http.HttpEndpoint;
import akka.javasdk.annotations.http.Post;
import akka.javasdk.client.ComponentClient;

@Acl(allow = @Acl.Matcher(principal = Acl.Principal.INTERNET))
@HttpEndpoint("/copilot")
public class CopilotEndpoint {

  public record AskRequest(String prompt) {}

  private final ComponentClient client;

  public CopilotEndpoint(ComponentClient client) {
    this.client = client;
  }

  @Post("/ask")
  public String ask(AskRequest req) {
    return client.forAgent()
      .inSession("default-session")
      .method(SimpleCopilot::ask)
      .invoke(req.prompt());
  }
}
