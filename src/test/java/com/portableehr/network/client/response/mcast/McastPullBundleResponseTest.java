package com.portableehr.network.client.response.mcast;

import com.portableehr.network.SerializationDeserializationTest;
import org.junit.Test;

public class McastPullBundleResponseTest extends SerializationDeserializationTest {
    @Test
    public void testMcastPullBundleResponse() throws Exception {
        test("mocks/client_backend_mcast_pullBundle_response.json", McastPullBundleResponse.class);
    }
}