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
 * Request sent to FeedHub to list {@link Mcast}s.
 * <pre><code>
 * {
 *    "feedAlias": "fiktivDP",
 *    "command": "pullBundle",
 *    "parameters": {@link McastPullBundleRequestParameters}
 * }
 * </code></pre>
 */
public class McastPullBundleRequest extends FeedBackendRequest {

    @JsonProperty("parameters")
    private McastPullBundleRequestParameters parameters = null;

    public McastPullBundleRequest() {}

    public McastPullBundleRequest(String feedAlias, RequestCommand command, McastPullBundleRequestParameters parameters) {
        super(feedAlias, command);
        this.parameters = parameters;
    }

    public McastPullBundleRequestParameters getParameters() {
        return parameters;
    }

    public void setParameters(McastPullBundleRequestParameters parameters) {
        this.parameters = parameters;
    }

}
