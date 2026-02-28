package com.hookfreight.errors;

import com.fasterxml.jackson.databind.JsonNode;

public final class AuthenticationException extends APIException {
  public AuthenticationException(JsonNode body) {
    super(401, body);
  }
}
