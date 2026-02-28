package com.hookfreight.services;

import com.fasterxml.jackson.databind.JsonNode;
import com.hookfreight.internal.HFHttpClient;
import com.hookfreight.internal.Pagination;
import java.util.Map;

public final class DeliveriesService {
  private final HFHttpClient http;

  public DeliveriesService(HFHttpClient http) {
    this.http = http;
  }

  public JsonNode list(Map<String, Object> params) {
    return unwrap(http.get("/deliveries", Pagination.clamp(params, Pagination.MAX_DELIVERIES_LIMIT)));
  }

  public JsonNode listByEvent(String eventId, Map<String, Object> params) {
    return unwrap(http.get("/events/" + eventId + "/deliveries", Pagination.clamp(params, Pagination.MAX_DELIVERIES_LIMIT)));
  }

  public void retry(String deliveryId) {
    http.post("/deliveries/" + deliveryId + "/retry", null);
  }

  public JsonNode queueStats() {
    return unwrap(http.get("/deliveries/queue/stats", null));
  }

  private JsonNode unwrap(JsonNode payload) {
    if (payload != null && payload.has("data")) {
      return payload.get("data");
    }
    return payload;
  }
}
