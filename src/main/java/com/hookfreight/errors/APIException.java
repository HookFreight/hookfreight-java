package com.hookfreight.errors;

import com.fasterxml.jackson.databind.JsonNode;

public class APIException extends HookfreightException {
  private final int status;
  private final JsonNode body;

  public APIException(int status, JsonNode body) {
    super(resolveMessage(status, body));
    this.status = status;
    this.body = body;
  }

  public int getStatus() {
    return status;
  }

  public JsonNode getBody() {
    return body;
  }

  private static String resolveMessage(int status, JsonNode body) {
    if (body != null && body.has("message") && body.get("message").isTextual()) {
      return body.get("message").asText();
    }
    return "API request failed with status " + status;
  }
}
