/*
 * Copyright © Portable EHR inc, 2026
 * https://portableehr.com/
 */

package com.portableehr.network.client.response.mcast;

import com.portableehr.model.mcast.Mcast;
import com.portableehr.network.ApiStatus;
import com.portableehr.network.client.response.FeedHubApiResponse;

/**
 * The response to the /backend/mcast [pushSingle] call
 * <pre><code>
 * {
 *   "requestStatus": {@link ApiStatus},
 *   "responseContent": {@link Mcast}
 * }
 * </code></pre>
 */
public class McastPushSingleResponse extends FeedHubApiResponse {

    private Mcast responseContent;

    public McastPushSingleResponse() {
    }

    public McastPushSingleResponse(ApiStatus requestStatus, Mcast responseContent) {
        super(requestStatus, responseContent);
    }

    @Override
    public Mcast getResponseContent() {
        return responseContent;
    }

    public void setResponseContent(Mcast responseContent) {
        this.responseContent = responseContent;
    }
}
