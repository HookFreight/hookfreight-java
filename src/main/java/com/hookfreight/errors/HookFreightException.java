package com.hookfreight.errors;

public class HookFreightException extends RuntimeException {
  public HookFreightException(String message) {
    super(message);
  }

  public HookFreightException(String message, Throwable cause) {
    super(message, cause);
  }
}
