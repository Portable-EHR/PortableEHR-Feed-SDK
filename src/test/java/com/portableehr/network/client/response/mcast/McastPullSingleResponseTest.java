package com.portableehr.network.client.response.mcast;

import com.portableehr.network.SerializationDeserializationTest;
import org.junit.Test;

public class McastPullSingleResponseTest extends SerializationDeserializationTest {
    @Test
    public void testMcastPullSingleResponse() throws Exception {
        test("mocks/client_backend_mcast_pullSingle_response.json", McastPullSingleResponse.class);
    }
}