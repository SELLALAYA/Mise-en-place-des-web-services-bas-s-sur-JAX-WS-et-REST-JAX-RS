package com.AYA.client.web;

import com.AYA.client.ws.Carburant;
import com.AYA.client.ws.StationWebService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/carburants")
public class CarburantServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        StationWebService ws = WsClient.get();
        String action = req.getParameter("action");

        if ("delete".equals(action)) {
            ws.deleteCarburant(Long.valueOf(req.getParameter("id")));
            resp.sendRedirect("carburants");
            return;
        }

        List<Carburant> carburants = ws.getCarburants();
        req.setAttribute("carburants", carburants);

        if ("edit".equals(action)) {
            Long id = Long.valueOf(req.getParameter("id"));
            for (Carburant c : carburants) {
                if (id.equals(c.getId())) req.setAttribute("edit", c);
            }
        }
        req.getRequestDispatcher("/WEB-INF/jsp/carburants.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        req.setCharacterEncoding("UTF-8");
        Carburant c = new Carburant();
        String id = req.getParameter("id");
        if (id != null && !id.isEmpty()) c.setId(Long.valueOf(id));
        c.setNom(req.getParameter("nom"));
        c.setDescription(req.getParameter("description"));
        WsClient.get().saveCarburant(c);
        resp.sendRedirect("carburants");
    }
}