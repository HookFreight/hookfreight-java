package com.hookfreight.services;

import com.fasterxml.jackson.databind.JsonNode;
import com.hookfreight.internal.ApiEnvelope;
import com.hookfreight.internal.HFHttpClient;
import com.hookfreight.internal.Pagination;
import java.util.Map;

public final class AppsService {
  private final HFHttpClient http;

  public AppsService(HFHttpClient http) {
    this.http = http;
  }

  public JsonNode list(Map<String, Object> params) {
    return unwrap(http.get("/apps", Pagination.clamp(params, Pagination.MAX_APPS_LIMIT)));
  }

  public JsonNode create(Map<String, Object> params) {
    return unwrap(http.post("/apps", params));
  }

  public JsonNode get(String appId) {
    return unwrap(http.get("/apps/" + appId, null));
  }

  public JsonNode update(String appId, Map<String, Object> params) {
    return unwrap(http.put("/apps/" + appId, params));
  }

  public JsonNode delete(String appId) {
    return unwrap(http.delete("/apps/" + appId));
  }

  private JsonNode unwrap(JsonNode payload) {
    if (payload != null && payload.has("data")) {
      return payload.get("data");
    }
    return payload;
  }
}
