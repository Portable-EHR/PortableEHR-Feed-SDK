/*
 * Copyright © Portable EHR inc, 2026
 * https://portableehr.com/
 */

package com.portableehr.model.mcast;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Any of the following Mcast Target Scope :<br><br>
 * <b>all</b> : All PEHR clients. This options it's restricted PEHR only.<br>
 * <b>feed</b> : All clients of the system creating the Mcast.<br>
 * <b>dispensary</b> : All clients of the organization to which the feed belongs.<br>
 * <b>consentList</b> : A list of consentable element UUID. *Coming soon*<br>
 * <b>clientList</b> : A list of clients feedItemIds.<br>
 * <b>backendItemClientLis</b> : A list of clients backendItemId. *Coming soon*<br>
 */
public enum McastTargetScopeEnum {
  ALL ("all"),
  FEED ("feed"),
  DISPENSARY ("dispensary"),
  CONSENT_LIST ("consentList"),
  CLIENT_LIST ("clientList"),
  BACKEND_ITEM_CLIENT_LIST ("backendItemClientLis");

  private final String value;

  McastTargetScopeEnum(String value) {
    this.value = value;
  }

  @Override
  @JsonValue
  public String toString() {
    return String.valueOf(value);
  }

  @JsonCreator
  public static McastTargetScopeEnum fromValue(String text) {
    for (McastTargetScopeEnum b : McastTargetScopeEnum.values()) {
      if (String.valueOf(b.value).equals(text)) {
        return b;
      }
    }
    return null;
  }
}
