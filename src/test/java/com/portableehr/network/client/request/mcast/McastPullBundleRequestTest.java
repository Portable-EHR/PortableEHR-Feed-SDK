package com.portableehr.network.client.request.mcast;

import com.portableehr.network.SerializationDeserializationTest;
import org.junit.Test;

public class McastPullBundleRequestTest  extends SerializationDeserializationTest {
    @Test
    public void testMcastPullBundleRequest() throws Exception {
        test("mocks/client_backend_mcast_pullBundle_request.json", McastPullBundleRequest.class);
    }

}