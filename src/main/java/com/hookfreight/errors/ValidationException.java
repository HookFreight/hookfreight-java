package com.hookfreight.errors;

import com.fasterxml.jackson.databind.JsonNode;

public final class ValidationException extends APIException {
  public ValidationException(JsonNode body) {
    super(400, body);
  }

  public JsonNode getErrors() {
    JsonNode body = getBody();
    if (body != null && body.has("errors")) {
      return body.get("errors");
    }
    return null;
  }
}
