/*
 * Copyright © Portable EHR inc, 2026
 * https://portableehr.com/
 */

package com.portableehr.model.mcast;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.portableehr.model.NotificationTemplate;
import com.portableehr.model.Text;

import java.util.Date;

/**
 * Mcast
 * <pre><code>
 * {
 *   "id": "00000000-0000-0000-0000-000000000000",
 *   "name": "This is an existing Mcast!",
 *   "feedAlias": "fiktivDP",
 *   "template": {@link NotificationTemplate},
 *   "targetScope": {@link McastTargetScopeEnum},
 *   "target": {@link McastTarget},
 *   "senderName": "{@link Text}",
 *   "phase": "{@link McastPhaseEnum}",
 *   "phaseStatus": "{@link McastPhaseStatusEnum}",
 *   "mutable": false,
 *   "numberOfClients": 123,
 *   "numberOfNotificationsRouted": 123,
 *   "numberOfSmsSent": 123,
 *   "numberOfPnsSent": 0,
 *   "numberOfEmailSent": 0,
 *   "numberOfDevices": 123,
 *   "createdOn": "2024-01-14T23:41:21:050Z",
 *   "lastUpdated": "2024-01-14T23:41:21:050Z"
 * }
 * </code></pre>
 */
public class Mcast {
  @JsonProperty("id")
  private String id = null;

  @JsonProperty("name")
  private String name = null;

  @JsonProperty("feedAlias")
  private String feedAlias = null;

  @JsonProperty("template")
  private NotificationTemplate template = null;

  @JsonProperty("targetScope")
  private McastTargetScopeEnum targetScope = null;

  @JsonProperty("target")
  private McastTarget target = null;

  @JsonProperty("senderName")
  private Text senderName = null;

  @JsonProperty("phase")
  private McastPhaseEnum phase = null;

  @JsonProperty("phaseStatus")
  private McastPhaseStatusEnum phaseStatus = null;

  @JsonProperty("mutable")
  private Boolean mutable = null;

  @JsonProperty("numberOfClients")
  private Integer numberOfClients = null;

  @JsonProperty("numberOfNotificationsRouted")
  private Integer numberOfNotificationsRouted = null;

  @JsonProperty("numberOfSmsSent")
  private Integer numberOfSmsSent = null;

  @JsonProperty("numberOfPnsSent")
  private Integer numberOfPnsSent = null;

  @JsonProperty("numberOfEmailSent")
  private Integer numberOfEmailSent = null;

  @JsonProperty("numberOfDevices")
  private Integer numberOfDevices = null;

  @JsonProperty("createdOn")
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
  private Date createdOn = null;

  @JsonProperty("lastUpdated")
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
  private Date lastUpdated = null;

  public Mcast() {
  }

  public Mcast(String id, String name, String feedAlias, NotificationTemplate template, McastTargetScopeEnum targetScope, McastTarget target, Text senderName, McastPhaseEnum phase,
               McastPhaseStatusEnum phaseStatus, Boolean mutable, Integer numberOfClients, Integer numberOfNotificationsRouted, Integer numberOfSmsSent, Integer numberOfPnsSent,
               Integer numberOfEmailSent, Integer numberOfDevices, Date createdOn, Date lastUpdated) {
    this.id = id;
    this.name = name;
    this.feedAlias = feedAlias;
    this.template = template;
    this.targetScope = targetScope;
    this.target = target;
    this.senderName = senderName;
    this.phase = phase;
    this.phaseStatus = phaseStatus;
    this.mutable = mutable;
    this.numberOfClients = numberOfClients;
    this.numberOfNotificationsRouted = numberOfNotificationsRouted;
    this.numberOfSmsSent = numberOfSmsSent;
    this.numberOfPnsSent = numberOfPnsSent;
    this.numberOfEmailSent = numberOfEmailSent;
    this.numberOfDevices = numberOfDevices;
    this.createdOn = createdOn;
    this.lastUpdated = lastUpdated;
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getFeedAlias() {
    return feedAlias;
  }

  public void setFeedAlias(String feedAlias) {
    this.feedAlias = feedAlias;
  }

  public NotificationTemplate getTemplate() {
    return template;
  }

  public void setTemplate(NotificationTemplate template) {
    this.template = template;
  }

  public McastTargetScopeEnum getTargetScope() {
    return targetScope;
  }

  public void setTargetScope(McastTargetScopeEnum targetScope) {
    this.targetScope = targetScope;
  }

  public McastTarget getTarget() {
    return target;
  }

  public void setTarget(McastTarget target) {
    this.target = target;
  }

  public Text getSenderName() {
    return senderName;
  }

  public void setSenderName(Text senderName) {
    this.senderName = senderName;
  }

  public McastPhaseEnum getPhase() {
    return phase;
  }

  public void setPhase(McastPhaseEnum phase) {
    this.phase = phase;
  }

  public McastPhaseStatusEnum getPhaseStatus() {
    return phaseStatus;
  }

  public void setPhaseStatus(McastPhaseStatusEnum phaseStatus) {
    this.phaseStatus = phaseStatus;
  }

  public Boolean getMutable() {
    return mutable;
  }

  public void setMutable(Boolean mutable) {
    this.mutable = mutable;
  }

  public Integer getNumberOfClients() {
    return numberOfClients;
  }

  public void setNumberOfClients(Integer numberOfClients) {
    this.numberOfClients = numberOfClients;
  }

  public Integer getNumberOfNotificationsRouted() {
    return numberOfNotificationsRouted;
  }

  public void setNumberOfNotificationsRouted(Integer numberOfNotificationsRouted) {
    this.numberOfNotificationsRouted = numberOfNotificationsRouted;
  }

  public Integer getNumberOfSmsSent() {
    return numberOfSmsSent;
  }

  public void setNumberOfSmsSent(Integer numberOfSmsSent) {
    this.numberOfSmsSent = numberOfSmsSent;
  }

  public Integer getNumberOfPnsSent() {
    return numberOfPnsSent;
  }

  public void setNumberOfPnsSent(Integer numberOfPnsSent) {
    this.numberOfPnsSent = numberOfPnsSent;
  }

  public Integer getNumberOfEmailSent() {
    return numberOfEmailSent;
  }

  public void setNumberOfEmailSent(Integer numberOfEmailSent) {
    this.numberOfEmailSent = numberOfEmailSent;
  }

  public Integer getNumberOfDevices() {
    return numberOfDevices;
  }

  public void setNumberOfDevices(Integer numberOfDevices) {
    this.numberOfDevices = numberOfDevices;
  }

  public Date getCreatedOn() {
    return createdOn;
  }

  public void setCreatedOn(Date createdOn) {
    this.createdOn = createdOn;
  }

  public Date getLastUpdated() {
    return lastUpdated;
  }

  public void setLastUpdated(Date lastUpdated) {
    this.lastUpdated = lastUpdated;
  }
}
