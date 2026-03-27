/*
 * Copyright © Portable EHR inc, 2026
 * https://portableehr.com/
 */

package com.portableehr.network.client.response.mcast;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.portableehr.network.ApiStatus;
import com.portableehr.network.client.response.FeedHubApiResponse;

/**
 * The response to the /backend/mcast [pullBundle] call
 * <pre><code>
 * {
 *   "requestStatus": {@link ApiStatus},
 *   "responseContent": {@link McastPullBundleResponseContent}
 * }
 * </code></pre>
 */
public class McastPullBundleResponse extends FeedHubApiResponse {

    @JsonProperty("responseContent")
    private McastPullBundleResponseContent responseContent = null;

    public McastPullBundleResponse() {
    }

    public McastPullBundleResponse(ApiStatus requestStatus, McastPullBundleResponseContent responseContent) {
        super(requestStatus, responseContent);
        this.responseContent = responseContent;
    }

    @Override
    public McastPullBundleResponseContent getResponseContent() {
        return responseContent;
    }

    public void setResponseContent(McastPullBundleResponseContent responseContent) {
        this.responseContent = responseContent;
    }
}
