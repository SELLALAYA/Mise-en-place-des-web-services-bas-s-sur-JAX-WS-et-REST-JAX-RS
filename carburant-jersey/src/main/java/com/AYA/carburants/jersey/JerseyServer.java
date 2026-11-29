package com.AYA.carburants.jersey;

import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.jackson.JacksonFeature;
import org.glassfish.jersey.server.ResourceConfig;

import java.net.URI;

public class JerseyServer {
    public static void main(String[] args) throws Exception {
        ResourceConfig rc = new ResourceConfig()
                .packages("com.AYA.carburants.jersey")
                .register(JacksonFeature.class);

        HttpServer server = GrizzlyHttpServerFactory.createHttpServer(
                URI.create("http://localhost:8081/api/"), rc);

        Runtime.getRuntime().addShutdownHook(new Thread(server::shutdownNow));

        System.out.println("Jersey prêt : http://localhost:8081/api/prix?station=Total%20Tanger&date=2026-11-10");
        System.out.println("Pour arrêter : carré rouge dans la fenêtre Run.");
        Thread.currentThread().join();   // garde le serveur actif
    }
}