package com.AYA.client;

import org.glassfish.jersey.jackson.JacksonFeature;

import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.core.GenericType;
import javax.ws.rs.core.MediaType;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ClientJaxRs {

    private static final String BASE_URL = "http://localhost:8080/carburant-backend/api";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nom de la station [Total Tanger] : ");
        String station = sc.nextLine().trim();
        if (station.isEmpty()) station = "Total Tanger";

        System.out.print("Date (yyyy-MM-dd) [2026-11-10] : ");
        String date = sc.nextLine().trim();
        if (date.isEmpty()) date = "2026-11-10";

        Client client = ClientBuilder.newClient().register(JacksonFeature.class);
        try {
            List<Map<String, Object>> prix = client.target(BASE_URL)
                    .path("prix")
                    .queryParam("station", station)
                    .queryParam("date", date)
                    .request(MediaType.APPLICATION_JSON)
                    .get(new GenericType<List<Map<String, Object>>>() {});

            System.out.println("\nPrix de la station \"" + station + "\" au " + date + " :");
            if (prix.isEmpty()) {
                System.out.println("  (aucun prix trouvé)");
            }
            for (Map<String, Object> p : prix) {
                System.out.println("  " + p.get("carburant") + " : " + p.get("prix") + " DH");
            }
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
            System.out.println("WildFly est-il lancé et le WAR déployé ?");
        } finally {
            client.close();
        }
    }
}