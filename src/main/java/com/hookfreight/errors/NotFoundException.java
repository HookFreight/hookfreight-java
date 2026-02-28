package com.hookfreight.errors;

import com.fasterxml.jackson.databind.JsonNode;

public final class NotFoundException extends APIException {
  public NotFoundException(JsonNode body) {
    super(404, body);
  }
}
