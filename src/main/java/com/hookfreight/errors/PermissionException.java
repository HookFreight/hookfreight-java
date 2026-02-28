package com.hookfreight.errors;

import com.fasterxml.jackson.databind.JsonNode;

public final class PermissionException extends APIException {
  public PermissionException(JsonNode body) {
    super(403, body);
  }
}
