package com.hookfreight.internal;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.TextNode;
import com.hookfreight.HookFreightConfig;
import com.hookfreight.errors.APIException;
import com.hookfreight.errors.AuthenticationException;
import com.hookfreight.errors.ConnectionException;
import com.hookfreight.errors.NotFoundException;
import com.hookfreight.errors.PermissionException;
import com.hookfreight.errors.ValidationException;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.StringJoiner;
import java.time.Duration;

public final class HFHttpClient {
  private static final String SDK_VERSION = "0.1.0";

  private final ObjectMapper objectMapper = new ObjectMapper();
  private final HttpClient httpClient;
  private final String baseUrl;
  private final String apiKey;
  private final Duration timeout;

  public HFHttpClient(HookFreightConfig config) {
    this.baseUrl = trimTrailingSlash(config.getBaseUrl());
    this.apiKey = config.getApiKey();
    this.timeout = config.getTimeout();
    this.httpClient = HttpClient.newBuilder().connectTimeout(config.getTimeout()).build();
  }

  public JsonNode get(String path, Map<String, Object> query) {
    return request("GET", path, query, null);
  }

  public JsonNode post(String path, Object body) {
    return request("POST", path, null, body);
  }

  public JsonNode put(String path, Object body) {
    return request("PUT", path, null, body);
  }

  public JsonNode delete(String path) {
    return request("DELETE", path, null, null);
  }

  private JsonNode request(String method, String path, Map<String, Object> query, Object body) {
    try {
      HttpRequest.Builder builder =
          HttpRequest.newBuilder()
              .uri(URI.create(buildUrl(path, query)))
              .timeout(timeout)
              .header("Content-Type", "application/json")
              .header("User-Agent", "hookfreight-java/" + SDK_VERSION);

      if (apiKey != null && !apiKey.isBlank()) {
        builder.header("Authorization", "Bearer " + apiKey);
      }

      if (body != null) {
        builder.method(method, HttpRequest.BodyPublishers.ofString(objectMapper.writeValueAsString(body)));
      } else {
        builder.method(method, HttpRequest.BodyPublishers.noBody());
      }

      HttpResponse<String> response =
          httpClient.send(builder.build(), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));

      JsonNode payload = decodeBody(response.body(), response.headers().firstValue("Content-Type").orElse(""));

      if (response.statusCode() < 200 || response.statusCode() >= 300) {
        throw mapError(response.statusCode(), payload);
      }

      return payload;
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new ConnectionException(e.getMessage(), e);
    } catch (APIException e) {
      throw e;
    } catch (IOException e) {
      throw new ConnectionException(e.getMessage(), e);
    }
  }

  private String buildUrl(String path, Map<String, Object> query) {
    String normalizedPath = path.startsWith("/") ? path : "/" + path;
    String full = baseUrl + normalizedPath;

    if (query == null || query.isEmpty()) {
      return full;
    }

    StringJoiner joiner = new StringJoiner("&");
    for (Map.Entry<String, Object> entry : query.entrySet()) {
      if (entry.getValue() == null) {
        continue;
      }
      String key = URLEncoder.encode(entry.getKey(), StandardCharsets.UTF_8);
      String value = URLEncoder.encode(String.valueOf(entry.getValue()), StandardCharsets.UTF_8);
      joiner.add(key + "=" + value);
    }

    String queryString = joiner.toString();
    return queryString.isEmpty() ? full : full + "?" + queryString;
  }

  private JsonNode decodeBody(String body, String contentType) {
    if (body == null || body.isEmpty()) {
      return objectMapper.createObjectNode();
    }

    if (contentType.toLowerCase().contains("application/json")) {
      try {
        return objectMapper.readTree(body);
      } catch (IOException ignored) {
        return TextNode.valueOf(body);
      }
    }

    return TextNode.valueOf(body);
  }

  private APIException mapError(int status, JsonNode body) {
    if (status == 400) {
      return new ValidationException(body);
    }
    if (status == 401) {
      return new AuthenticationException(body);
    }
    if (status == 403) {
      return new PermissionException(body);
    }
    if (status == 404) {
      return new NotFoundException(body);
    }
    return new APIException(status, body);
  }

  private static String trimTrailingSlash(String input) {
    if (input == null || input.isBlank()) {
      return "https://api.hookfreight.com/v1";
    }
    int end = input.length();
    while (end > 0 && input.charAt(end - 1) == '/') {
      end--;
    }
    return input.substring(0, end);
  }
}
