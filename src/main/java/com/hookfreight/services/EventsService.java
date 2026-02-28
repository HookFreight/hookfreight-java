package com.hookfreight.services;

import com.fasterxml.jackson.databind.JsonNode;
import com.hookfreight.internal.HFHttpClient;
import com.hookfreight.internal.Pagination;
import java.util.Map;

public final class EventsService {
  private final HFHttpClient http;

  public EventsService(HFHttpClient http) {
    this.http = http;
  }

  public JsonNode list(Map<String, Object> params) {
    return unwrap(http.get("/events", Pagination.clamp(params, Pagination.MAX_EVENTS_LIMIT)));
  }

  public JsonNode get(String eventId) {
    return unwrap(http.get("/events/" + eventId, null));
  }

  public JsonNode listByEndpoint(String endpointId, Map<String, Object> params) {
    return unwrap(http.get("/endpoints/" + endpointId + "/events", Pagination.clamp(params, Pagination.MAX_EVENTS_LIMIT)));
  }

  public void replay(String eventId) {
    http.post("/events/" + eventId + "/replay", null);
  }

  private JsonNode unwrap(JsonNode payload) {
    if (payload != null && payload.has("data")) {
      return payload.get("data");
    }
    return payload;
  }
}
