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

    public McastPushSingleResponse() {
    }

}
