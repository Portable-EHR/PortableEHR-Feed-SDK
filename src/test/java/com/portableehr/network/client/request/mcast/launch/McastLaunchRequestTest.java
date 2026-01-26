package com.portableehr.network.client.request.mcast.launch;

import com.portableehr.network.SerializationDeserializationTest;
import com.portableehr.network.client.request.mcast.McastPullSingleRequest;
import org.junit.Test;

public class McastLaunchRequestTest extends SerializationDeserializationTest {
    @Test
    public void testMcastLaunchRequest() throws Exception {
        test("mocks/client_backend_mcast_launch_pushSingle_request.json", McastLaunchRequest.class);
    }

}