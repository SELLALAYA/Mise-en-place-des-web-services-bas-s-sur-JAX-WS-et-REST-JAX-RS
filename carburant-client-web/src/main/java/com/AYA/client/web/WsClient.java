package com.AYA.client.web;

import com.AYA.client.ws.StationService;
import com.AYA.client.ws.StationWebService;

public class WsClient {
    private static StationWebService port;

    public static synchronized StationWebService get() {
        if (port == null) {
            port = new StationService().getStationWebServicePort();
        }
        return port;
    }
}