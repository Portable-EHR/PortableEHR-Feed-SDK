package com.portableehr.network.client.request.mcast;

import com.portableehr.network.SerializationDeserializationTest;
import org.junit.Test;

public class McastPullSingleRequestTest extends SerializationDeserializationTest {
    @Test
    public void testMcastPullSingleRequest() throws Exception {
        test("mocks/client_backend_mcast_pullSingle_request.json", McastPullSingleRequest.class);
    }

}