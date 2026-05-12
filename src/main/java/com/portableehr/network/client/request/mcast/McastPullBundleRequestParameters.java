/*
 * Copyright © Portable EHR inc, 2026
 * https://portableehr.com/
 */

package com.portableehr.network.client.request.mcast;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.portableehr.model.mcast.McastPhaseEnum;
import com.portableehr.model.mcast.McastPhaseStatusEnum;

/**
 * The parameters to sent in the shared element pull single request.
 * <pre><code>
 * {
 *      "phase": {@link com.portableehr.model.mcast.McastPhaseEnum}, // OPTIONAL
 *      "phaseStatus" : {@link com.portableehr.model.mcast.McastPhaseEnum}, // OPTIONAL
 *      "maxItems" : 10,
 *      "offset" : 0
 * }
 * </code></pre>
 */
public class McastPullBundleRequestParameters {

    @JsonProperty("phase")
    private McastPhaseEnum phase = null;

    @JsonProperty("phaseStatus")
    private McastPhaseStatusEnum phaseStatus = null;

    @JsonProperty("maxItems")
    private Integer maxItems = null;

    @JsonProperty("offset")
    private Integer offset = null;

    public McastPullBundleRequestParameters() {
    }

    public McastPullBundleRequestParameters(McastPhaseEnum phase, McastPhaseStatusEnum phaseStatus, Integer maxItems, Integer offset) {
        this.phase = phase;
        this.phaseStatus = phaseStatus;
        this.maxItems = maxItems;
        this.offset = offset;
    }

    public McastPhaseEnum getPhase() {
        return phase;
    }

    public void setPhase(McastPhaseEnum phase) {
        this.phase = phase;
    }

    public McastPhaseStatusEnum getPhaseStatus() {
        return phaseStatus;
    }

    public void setPhaseStatus(McastPhaseStatusEnum phaseStatus) {
        this.phaseStatus = phaseStatus;
    }

    public Integer getMaxItems() {
        return maxItems;
    }

    public void setMaxItems(Integer maxItems) {
        this.maxItems = maxItems;
    }

    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }
}
