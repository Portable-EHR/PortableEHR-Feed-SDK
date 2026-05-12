/*
 * Copyright © Portable EHR inc, 2026
 * https://portableehr.com/
 */

package com.portableehr.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * NotificationTemplate
 * <pre><code>
 * {
 *   "subject": {@link Text},
 *   "summary": {@link Text},
 *   "description": {@link Text},
 *   "alias": "some_notification_template_alias"
 * }
 * </code></pre>
 */
public class NotificationTemplate {

  @JsonProperty("subject")
  private Text subject = null;

  @JsonProperty("summary")
  private Text summary = null;

  @JsonProperty("description")
  private Text description = null;

  @JsonProperty("alias")
  private String  alias = null;

  public NotificationTemplate() {
  }

  public NotificationTemplate(Text subject, Text summary, Text description, String alias) {
    this.subject = subject;
    this.summary = summary;
    this.description = description;
    this.alias = alias;
  }

  public Text getSubject() {
    return subject;
  }

  public void setSubject(Text subject) {
    this.subject = subject;
  }

  public Text getSummary() {
    return summary;
  }

  public void setSummary(Text summary) {
    this.summary = summary;
  }

  public Text getDescription() {
    return description;
  }

  public void setDescription(Text description) {
    this.description = description;
  }

  public String getAlias() {
    return alias;
  }

  public void setAlias(String alias) {
    this.alias = alias;
  }
}
