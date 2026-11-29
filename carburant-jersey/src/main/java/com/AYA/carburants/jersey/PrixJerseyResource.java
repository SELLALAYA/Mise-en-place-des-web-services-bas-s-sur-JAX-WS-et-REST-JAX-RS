package com.AYA.carburants.jersey;

import com.AYA.carburants.dao.CarburantDao;
import com.AYA.carburants.dto.PrixDTO;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/prix")
public class PrixJerseyResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<PrixDTO> prix(@QueryParam("station") String station,
                              @QueryParam("date") String date) {
        return new CarburantDao().getPrix(station, date);
    }
}