package com.portableehr.network.server.request.client;

import com.portableehr.network.SerializationDeserializationTest;
import org.junit.Test;

public class ClientStatusRequestTest extends SerializationDeserializationTest {

    @Test
    public void testClientStatusRequest() throws Exception {
        test("mocks/server_feed_client_status_request.json", ClientStatusRequest.class);
    }

    @Test
    public void testClientStatusRequestError() throws Exception {
        test("mocks/server_feed_client_status_request_error.json", ClientStatusRequest.class);
    }

}