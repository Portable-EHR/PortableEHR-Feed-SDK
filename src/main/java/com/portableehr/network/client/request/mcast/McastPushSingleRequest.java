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
 * Request sent to FeedHub to create a {@link Mcast}.
 * <pre><code>
 * {
 *    "feedAlias": "fiktivDP",
 *    "command": "pushSingle",
 *    "parameters": {@link Mcast}
 * }
 * </code></pre>
 */
public class McastPushSingleRequest extends FeedBackendRequest {

    @JsonProperty("parameters")
    private Mcast parameters = null;

    public McastPushSingleRequest() {}

    public McastPushSingleRequest(String feedAlias, RequestCommand command, Mcast parameters) {
        super(feedAlias, command);
        this.parameters = parameters;
    }

    public Mcast getParameters() {
        return parameters;
    }

    public void setParameters(Mcast parameters) {
        this.parameters = parameters;
    }

}
