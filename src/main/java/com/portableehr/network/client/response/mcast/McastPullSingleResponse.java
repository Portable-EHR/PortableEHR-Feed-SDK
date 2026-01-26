/*
 * Copyright © Portable EHR inc, 2026
 * https://portableehr.com/
 */

package com.portableehr.network.client.response.mcast;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.portableehr.model.mcast.Mcast;
import com.portableehr.network.ApiStatus;
import com.portableehr.network.client.response.FeedHubApiResponse;

import java.util.List;

/**
 * The response to the /backend/mcast [pullSingle] call
 * <pre><code>
 * {
 *   "requestStatus": {@link ApiStatus},
 *   "responseContent": {@link Mcast}
 * }
 * </code></pre>
 */
public class McastPullSingleResponse extends FeedHubApiResponse {

    @JsonProperty("responseContent")
    private Mcast responseContent = null;

    public McastPullSingleResponse() {
    }

    public McastPullSingleResponse(ApiStatus requestStatus, Mcast responseContent) {
        super(requestStatus, responseContent);
        this.responseContent = responseContent;
    }

    @Override
    public Mcast getResponseContent() {
        return responseContent;
    }

    public void setResponseContent(Mcast responseContent) {
        this.responseContent = responseContent;
    }
}
