/*
 * Copyright © Portable EHR inc, 2024
 * https://portableehr.com/
 */

package com.portableehr.network.client.response.client;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.portableehr.model.BackendClient;
import com.portableehr.model.Client;
import com.portableehr.model.ClientAdmissionStatus;
import com.portableehr.network.ApiStatus;
import com.portableehr.network.client.response.FeedHubApiResponse;
import com.portableehr.network.server.request.FeedItemError;
import com.portableehr.network.server.request.FeedItemStatusUpdateResponseContent;

import java.util.List;
import java.util.UUID;

/**
 * The response content to the /backend/client [pushSingle] call
 * <pre><code>
 * {
 *   "feedItemId": "00000000-0000-0000-0000-000000000000",
 *   "backendItemId": "00000000-0000-0000-0000-000000000000",
 *   "backendItem": {@link BackendClient}
 *   "admission": {@link ClientAdmissionStatus},
 *   "errors": [{@link ClientAdmissionStatus}]
 * }
 * </code></pre>
 */
public class ClientPushSingleResponseContent extends FeedItemStatusUpdateResponseContent {

    @JsonProperty("feedItemId")
    private UUID feedItemId = null;

    @JsonProperty("backendItemId")
    private UUID backendItemId = null;

    @JsonProperty("backendItem")
    private BackendClient backendItem = null;

    @JsonProperty("admission")
    private ClientAdmissionStatus admission = null;

    public ClientPushSingleResponseContent() {
    }

    public ClientPushSingleResponseContent(List<FeedItemError> errors, UUID feedItemId, UUID backendItemId, BackendClient backendItem, ClientAdmissionStatus admission) {
        super(errors);
        this.feedItemId = feedItemId;
        this.backendItemId = backendItemId;
        this.backendItem = backendItem;
        this.admission = admission;
    }

    public UUID getFeedItemId() {
        return feedItemId;
    }

    public void setFeedItemId(UUID feedItemId) {
        this.feedItemId = feedItemId;
    }

    public UUID getBackendItemId() {
        return backendItemId;
    }

    public void setBackendItemId(UUID backendItemId) {
        this.backendItemId = backendItemId;
    }

    public BackendClient getBackendItem() {
        return backendItem;
    }

    public void setBackendItem(BackendClient backendItem) {
        this.backendItem = backendItem;
    }

    public ClientAdmissionStatus getAdmission() {
        return admission;
    }

    public void setAdmission(ClientAdmissionStatus admission) {
        this.admission = admission;
    }
}
