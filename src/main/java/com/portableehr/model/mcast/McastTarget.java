/*
 * Copyright © Portable EHR inc, 2026
 * https://portableehr.com/
 */

package com.portableehr.model.mcast;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * McastTarget
 * <pre><code>
 * {
 *   "scope": {@link McastTargetScopeEnum},
 *   "list": ["abc", ... , "xyz"]
 * }
 * </code></pre>
 */
public class McastTarget {

  @JsonProperty("scope")
  private McastTargetScopeEnum scope = null;

  @JsonProperty("list")
  private List<String> list = null;

  public McastTarget() {
  }

  public McastTarget(McastTargetScopeEnum scope, List<String> list) {
    this.scope = scope;
    this.list = list;
  }

  public McastTargetScopeEnum getScope() {
    return scope;
  }

  public void setScope(McastTargetScopeEnum scope) {
    this.scope = scope;
  }

  public List<String> getList() {
    return list;
  }

  public void setList(List<String> list) {
    this.list = list;
  }
}
