/*
 * Copyright © Portable EHR inc, 2026
 * https://portableehr.com/
 */

package com.portableehr.network.client.response.mcast;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.portableehr.model.mcast.Mcast;
import com.portableehr.network.client.response.idIssuers.IdIssuersResponse;

import java.util.List;

/**
 * The responseContent field for the {@link IdIssuersResponse}
 * <pre><code>
 * {
 *  "offset": 0,
 *  "hasMore": false,
 *  "results" : [
 *       {@link Mcast}1,
 *       {@link Mcast}2,
 *       ...
 *       {@link Mcast}N
 *  ]
 * }
 * </code></pre>
 */
public class McastPullBundleResponseContent {

    @JsonProperty("offset")
    private Integer offset;

    @JsonProperty("hasMore")
    private Boolean hasMore;

    @JsonProperty("results")
    private List<Mcast> results;

    public McastPullBundleResponseContent() {
    }

    public McastPullBundleResponseContent(Integer offset, Boolean hasMore, List<Mcast> results) {
        this.offset = offset;
        this.hasMore = hasMore;
        this.results = results;
    }

    public List<Mcast> getResults() {
        return results;
    }

    public void setResult(List<Mcast> result) {
        this.results = results;
    }
}
