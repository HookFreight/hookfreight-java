package com.hookfreight.internal;

import java.util.HashMap;
import java.util.Map;

public final class Pagination {
  public static final int MAX_APPS_LIMIT = 1000;
  public static final int MAX_ENDPOINTS_LIMIT = 1000;
  public static final int MAX_EVENTS_LIMIT = 50;
  public static final int MAX_DELIVERIES_LIMIT = 1000;

  private Pagination() {}

  public static Map<String, Object> clamp(Map<String, Object> params, int maxLimit) {
    if (params == null || params.isEmpty()) {
      return null;
    }

    Map<String, Object> out = new HashMap<>();
    out.putAll(params);

    Object limitObj = out.get("limit");
    if (limitObj instanceof Number) {
      int limit = ((Number) limitObj).intValue();
      if (limit < 1) {
        limit = 1;
      }
      if (limit > maxLimit) {
        limit = maxLimit;
      }
      out.put("limit", limit);
    }

    Object offsetObj = out.get("offset");
    if (offsetObj instanceof Number) {
      int offset = ((Number) offsetObj).intValue();
      if (offset < 0) {
        offset = 0;
      }
      out.put("offset", offset);
    }

    return out.isEmpty() ? null : out;
  }
}
