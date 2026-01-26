package com.portableehr.network.client.request.mcast;

import com.portableehr.network.SerializationDeserializationTest;
import org.junit.Test;

public class McastPushSingleRequestTest extends SerializationDeserializationTest {
    @Test
    public void testMcastPushSingleRequest() throws Exception {
        test("mocks/client_backend_mcast_pushSingle_request.json", McastPushSingleRequest.class);
    }

}