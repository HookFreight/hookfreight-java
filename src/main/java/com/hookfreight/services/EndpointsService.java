package com.hookfreight.services;

import com.fasterxml.jackson.databind.JsonNode;
import com.hookfreight.internal.HFHttpClient;
import com.hookfreight.internal.Pagination;
import java.util.Map;

public final class EndpointsService {
  private final HFHttpClient http;

  public EndpointsService(HFHttpClient http) {
    this.http = http;
  }

  public JsonNode list(String appId, Map<String, Object> params) {
    return unwrap(http.get("/apps/" + appId + "/endpoints", Pagination.clamp(params, Pagination.MAX_ENDPOINTS_LIMIT)));
  }

  public JsonNode create(Map<String, Object> params) {
    return unwrap(http.post("/endpoints", params));
  }

  public JsonNode get(String endpointId) {
    return unwrap(http.get("/endpoints/" + endpointId, null));
  }

  public JsonNode update(String endpointId, Map<String, Object> params) {
    return unwrap(http.put("/endpoints/" + endpointId, params));
  }

  public JsonNode delete(String endpointId) {
    return unwrap(http.delete("/endpoints/" + endpointId));
  }

  private JsonNode unwrap(JsonNode payload) {
    if (payload != null && payload.has("data")) {
      return payload.get("data");
    }
    return payload;
  }
}
