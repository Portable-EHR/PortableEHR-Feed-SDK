/*
 * Copyright © Portable EHR inc, 2026
 * https://portableehr.com/
 */

package com.portableehr.network.client.request.mcast;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

/**
 * The parameters to sent in the mcast pull single request.
 * <pre><code>
 * {
 *      "id" : 00000000-0000-0000-0000-000000000000
 * }
 * </code></pre>
 */
public class McastPullSingleRequestParameters {

    @JsonProperty("id")
    private UUID id = null;

    public McastPullSingleRequestParameters() {
    }

    public McastPullSingleRequestParameters(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

}
