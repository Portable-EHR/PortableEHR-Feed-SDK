/*
 * Copyright © Portable EHR inc, 2026
 * https://portableehr.com/
 */

package com.portableehr.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

/**
 * Text
 * <pre><code>
 * {
 *   "renderer": {@link i18TextRendererEnum},
 *   "languages": [[{@link LanguageEnum}] => [string], ...],
 *   "alias": "AN_ALIAS_FOR_THE_TEXT"
 * }
 * </code></pre>
 */
public class Text {
  @JsonProperty("renderer")
  private i18TextRendererEnum renderer = null;

  @JsonProperty("languages")
  private Map<LanguageEnum, String> languages = null;

  @JsonProperty("alias")
  private String alias = null;

  public Text() {
  }

  public Text(i18TextRendererEnum renderer, Map<LanguageEnum, String> languages, String alias) {
    this.renderer = renderer;
    this.languages = languages;
    this.alias = alias;
  }

  public i18TextRendererEnum getRenderer() {
    return renderer;
  }

  public void setRenderer(i18TextRendererEnum renderer) {
    this.renderer = renderer;
  }

  public Map<LanguageEnum, String> getLanguages() {
    return languages;
  }

  public void setLanguages(Map<LanguageEnum, String> languages) {
    this.languages = languages;
  }

  public String getAlias() {
    return alias;
  }

  public void setAlias(String alias) {
    this.alias = alias;
  }
}
