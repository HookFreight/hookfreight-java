package com.hookfreight;

import java.time.Duration;

public final class HookFreightConfig {
  private String apiKey;
  private String baseUrl = "https://api.hookfreight.com/v1";
  private Duration timeout = Duration.ofSeconds(30);

  public String getApiKey() {
    return apiKey;
  }

  public HookFreightConfig setApiKey(String apiKey) {
    this.apiKey = apiKey;
    return this;
  }

  public String getBaseUrl() {
    return baseUrl;
  }

  public HookFreightConfig setBaseUrl(String baseUrl) {
    if (baseUrl != null && !baseUrl.isBlank()) {
      this.baseUrl = baseUrl;
    }
    return this;
  }

  public Duration getTimeout() {
    return timeout;
  }

  public HookFreightConfig setTimeout(Duration timeout) {
    if (timeout != null && !timeout.isNegative() && !timeout.isZero()) {
      this.timeout = timeout;
    }
    return this;
  }
}
