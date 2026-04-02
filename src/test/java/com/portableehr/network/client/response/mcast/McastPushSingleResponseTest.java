package com.portableehr.network.client.response.mcast;

import com.portableehr.network.SerializationDeserializationTest;
import org.junit.Test;

public class McastPushSingleResponseTest extends SerializationDeserializationTest {
    @Test
    public void testMcastPushSingleResponse() throws Exception {
        test("mocks/client_backend_mcast_pushSingle_response.json", McastPushSingleResponse.class);
    }
}