package com.hookfreight;

import com.hookfreight.internal.HFHttpClient;
import com.hookfreight.services.AppsService;
import com.hookfreight.services.DeliveriesService;
import com.hookfreight.services.EndpointsService;
import com.hookfreight.services.EventsService;

public final class Hookfreight {
  public final AppsService apps;
  public final EndpointsService endpoints;
  public final EventsService events;
  public final DeliveriesService deliveries;

  public Hookfreight() {
    this(new HookfreightConfig());
  }

  public Hookfreight(HookfreightConfig config) {
    HFHttpClient http = new HFHttpClient(config);
    this.apps = new AppsService(http);
    this.endpoints = new EndpointsService(http);
    this.events = new EventsService(http);
    this.deliveries = new DeliveriesService(http);
  }
}
