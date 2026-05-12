/*
 * Copyright © Portable EHR inc, 2026
 * https://portableehr.com/
 */

package com.portableehr.model.mcast;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Any of the following Mcast Phase :<br><br>
 * <b>editing</b> : The mcast was created, but it has not started running yet. Modifications are allowed.<br>
 * <b>running</b> : The mcast is executing. No modifications are allowed.<br>
 */
public enum McastPhaseEnum {
  EDITING ("editing"),
  RUNNING ("running");

  private final String value;

  McastPhaseEnum(String value) {
    this.value = value;
  }

  @Override
  @JsonValue
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static McastPhaseEnum fromValue(String text) {
    for (McastPhaseEnum b : McastPhaseEnum.values()) {
      if (String.valueOf(b.value).equals(text)) {
        return b;
      }
    }
    return null;
  }
}
