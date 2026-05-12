/*
 * Copyright © Portable EHR inc, 2026
 * https://portableehr.com/
 */

package com.portableehr.model.mcast;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Any of the following Mcast Phase Status :<br><br>
 * <b>pending</b> : The phase will be started soon by PEHR.<br>
 * <b>started</b> : The phase is in progress.<br>
 * <b>success</b> : The phase finish successfully.<br>
 * <b>error</b> : The phase finish with an error.<br>
 */
public enum McastPhaseStatusEnum {
  PENDING ("pending"),
  STARTED ("started"),
  SUCCESS ("success"),
  ERROR ("error");

  private final String value;

  McastPhaseStatusEnum(String value) {
    this.value = value;
  }

  @Override
  @JsonValue
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static McastPhaseStatusEnum fromValue(String text) {
    for (McastPhaseStatusEnum b : McastPhaseStatusEnum.values()) {
      if (String.valueOf(b.value).equals(text)) {
        return b;
      }
    }
    return null;
  }
}
