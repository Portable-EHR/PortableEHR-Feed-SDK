/*
 * Copyright © Portable EHR inc, 2026
 * https://portableehr.com/
 */

package com.portableehr.network.client.request.mcast;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.portableehr.model.mcast.Mcast;
import com.portableehr.network.RequestCommand;
import com.portableehr.network.client.request.FeedBackendRequest;

/**
 * Request sent to FeedHub to pull a single {@link Mcast}s.
 * <pre><code>
 * {
 *    "feedAlias": "fiktivDP",
 *    "command": "pullSingle",
 *    "parameters": {@link McastPullSingleRequestParameters}
 * }
 * </code></pre>
 */
public class McastPullSingleRequest extends FeedBackendRequest {

    @JsonProperty("parameters")
    private McastPullSingleRequestParameters parameters = null;

    public McastPullSingleRequest() {}

    public McastPullSingleRequest(String feedAlias, RequestCommand command, McastPullSingleRequestParameters parameters) {
        super(feedAlias, command);
        this.parameters = parameters;
    }

    public McastPullSingleRequestParameters getParameters() {
        return parameters;
    }

    public void setParameters(McastPullSingleRequestParameters parameters) {
        this.parameters = parameters;
    }

}
