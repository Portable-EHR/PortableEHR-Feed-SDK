/*
 * Copyright © Portable EHR inc, 2026
 * https://portableehr.com/
 */

package com.portableehr.network.client.request.mcast.launch;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.portableehr.model.mcast.Mcast;
import com.portableehr.network.RequestCommand;
import com.portableehr.network.client.request.FeedBackendRequest;
import com.portableehr.network.client.request.mcast.McastPullSingleRequestParameters;

/**
 * Request sent to FeedHub to launch a {@link Mcast}.
 * <pre><code>
 * {
 *    "feedAlias": "fiktivDP",
 *    "command": "pushSingle",
 *    "parameters": {@link McastLaunchRequestParameters}
 * }
 * </code></pre>
 */
public class McastLaunchRequest extends FeedBackendRequest {

    @JsonProperty("parameters")
    private McastLaunchRequestParameters parameters = null;

    public McastLaunchRequest() {}

    public McastLaunchRequest(String feedAlias, RequestCommand command, McastLaunchRequestParameters parameters) {
        super(feedAlias, command);
        this.parameters = parameters;
    }

    public McastLaunchRequestParameters getParameters() {
        return parameters;
    }

    public void setParameters(McastLaunchRequestParameters parameters) {
        this.parameters = parameters;
    }

}
