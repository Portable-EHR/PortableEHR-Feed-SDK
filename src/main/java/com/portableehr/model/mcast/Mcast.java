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
}
