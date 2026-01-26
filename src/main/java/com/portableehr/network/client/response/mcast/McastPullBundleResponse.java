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
 * The response to the /backend/mcast [pullBundle] call
 * <pre><code>
 * {
 *   "requestStatus": {@link ApiStatus},
 *   "responseContent": [{@link Mcast}]
 * }
 * </code></pre>
 */
public class McastPullBundleResponse extends FeedHubApiResponse {

    @JsonProperty("responseContent")
    private List<Mcast> responseContent = null;

    public McastPullBundleResponse() {
    }

    public McastPullBundleResponse(ApiStatus requestStatus, List<Mcast> responseContent) {
        super(requestStatus, responseContent);
        this.responseContent = responseContent;
    }

    @Override
    public List<Mcast> getResponseContent() {
        return responseContent;
    }

    public void setResponseContent(List<Mcast> responseContent) {
        this.responseContent = responseContent;
    }
}
