package com.AYA.client.web;

import com.AYA.client.ws.StationWebService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/prix")
public class PrixServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        StationWebService ws = WsClient.get();

        String station = req.getParameter("station");
        String date = req.getParameter("date");
        if (station != null && !station.isEmpty() && date != null && !date.isEmpty()) {
            req.setAttribute("resultat", ws.getPrix(station, date));   // getPrix(nom_station, date)
            req.setAttribute("rStation", station);
            req.setAttribute("rDate", date);
        }
        charger(req, ws);
        req.getRequestDispatcher("/WEB-INF/jsp/prix.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        StationWebService ws = WsClient.get();
        try {
            Long stationId = Long.valueOf(req.getParameter("stationId"));
            Long carburantId = Long.valueOf(req.getParameter("carburantId"));
            String date = req.getParameter("date");
            double prix = Double.parseDouble(req.getParameter("prix").replace(',', '.'));
            ws.setPrix(stationId, carburantId, date, prix);
            req.setAttribute("message", "Prix enregistré.");
        } catch (Exception e) {
            req.setAttribute("erreur", "Saisie invalide : " + e.getMessage());
        }
        charger(req, ws);
        req.getRequestDispatcher("/WEB-INF/jsp/prix.jsp").forward(req, resp);
    }

    private void charger(HttpServletRequest req, StationWebService ws) {
        req.setAttribute("stations", ws.getStations());
        req.setAttribute("carburants", ws.getCarburants());
    }
}