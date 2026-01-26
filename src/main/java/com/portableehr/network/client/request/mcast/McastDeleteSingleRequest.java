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
 * Request sent to FeedHub to delete a single {@link Mcast}s.
 * <pre><code>
 * {
 *    "feedAlias": "fiktivDP",
 *    "command": "deleteSingle",
 *    "parameters": {@link McastDeleteSingleRequestParameters}
 * }
 * </code></pre>
 */
public class McastDeleteSingleRequest extends FeedBackendRequest {

    @JsonProperty("parameters")
    private McastDeleteSingleRequestParameters parameters = null;

    public McastDeleteSingleRequest() {}

    public McastDeleteSingleRequest(String feedAlias, RequestCommand command, McastDeleteSingleRequestParameters parameters) {
        super(feedAlias, command);
        this.parameters = parameters;
    }

    public McastDeleteSingleRequestParameters getParameters() {
        return parameters;
    }

    public void setParameters(McastDeleteSingleRequestParameters parameters) {
        this.parameters = parameters;
    }

}
