# hookfreight-java

Official Java SDK for [HookFreight](https://hookfreight.com).

## Installation

Maven:

```xml
<dependency>
  <groupId>com.hookfreight</groupId>
  <artifactId>hookfreight</artifactId>
  <version>0.1.0</version>
</dependency>
```

## Quick Start

```java
import com.hookfreight.HookFreight;
import com.hookfreight.HookFreightConfig;
import java.util.Map;

HookFreight hf = new HookFreight(new HookFreightConfig().setApiKey("hf_sk_..."));

var deliveries = hf.deliveries.list(Map.of("limit", 10));
System.out.println(deliveries);
```

## Features

- Apps: list/create/get/update/delete
- Endpoints: list/create/get/update/delete
- Events: list/get/listByEndpoint/replay
- Deliveries: list/listByEvent/retry/queueStats
- API key auth and self-hosted base URL override
- Typed exception hierarchy for API and connection errors

## License

Apache-2.0
