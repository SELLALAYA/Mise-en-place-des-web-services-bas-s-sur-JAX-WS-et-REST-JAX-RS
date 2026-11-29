package com.AYA.client.web;

import com.AYA.client.ws.Station;
import com.AYA.client.ws.StationWebService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/stations")
public class StationServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        StationWebService ws = WsClient.get();
        String action = req.getParameter("action");

        if ("delete".equals(action)) {
            ws.deleteStation(Long.valueOf(req.getParameter("id")));
            resp.sendRedirect("stations");
            return;
        }

        List<Station> stations = ws.getStations();
        req.setAttribute("stations", stations);

        if ("edit".equals(action)) {                       // pré-remplit le formulaire
            Long id = Long.valueOf(req.getParameter("id"));
            for (Station s : stations) {
                if (id.equals(s.getId())) req.setAttribute("edit", s);
            }
        }
        req.getRequestDispatcher("/WEB-INF/jsp/stations.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        Station s = new Station();
        String id = req.getParameter("id");
        if (id != null && !id.isEmpty()) s.setId(Long.valueOf(id));   // modification
        s.setNom(req.getParameter("nom"));
        s.setVille(req.getParameter("ville"));
        s.setAdresse(req.getParameter("adresse"));
        WsClient.get().saveStation(s);
        resp.sendRedirect("stations");
    }
}