package com.hookfreight.errors;

public class HookfreightException extends RuntimeException {
  public HookfreightException(String message) {
    super(message);
  }

  public HookfreightException(String message, Throwable cause) {
    super(message, cause);
  }
}
