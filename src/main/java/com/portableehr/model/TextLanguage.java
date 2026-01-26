/*
 * Copyright © Portable EHR inc, 2026
 * https://portableehr.com/
 */

package com.portableehr.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * TextLanguage
 * <pre><code>
 * {
 *     "language": {@link LanguageEnum},
 *     "value": "The version of the {@link Text} on the specified 'language'"
 * }
 * </code></pre>
 */
public class TextLanguage {
  @JsonProperty("language")
  private LanguageEnum language = null;

  @JsonProperty("value")
  private String value = null;

  public TextLanguage() {
  }

  public TextLanguage(LanguageEnum language, String value) {
    this.language = language;
    this.value = value;
  }

  public LanguageEnum getLanguage() {
    return language;
  }

  public void setLanguage(LanguageEnum language) {
    this.language = language;
  }

  public String getValue() {
    return value;
  }

  public void setValue(String value) {
    this.value = value;
  }
}
