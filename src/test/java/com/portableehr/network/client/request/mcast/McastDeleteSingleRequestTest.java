package com.portableehr.network.client.request.mcast;

import com.portableehr.network.SerializationDeserializationTest;
import org.junit.Test;

public class McastDeleteSingleRequestTest extends SerializationDeserializationTest {
    @Test
    public void testMcastDeleteSingleRequest() throws Exception {
        test("mocks/client_backend_mcast_deleteSingle_request.json", McastDeleteSingleRequest.class);
    }

}