package com.AYA.carburants.ws;

import com.AYA.carburants.dao.CarburantDao;
import com.AYA.carburants.dto.PrixDTO;
import com.AYA.carburants.model.Carburant;
import com.AYA.carburants.model.HistoCarb;
import com.AYA.carburants.model.Station;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import java.util.List;

@WebService(serviceName = "StationService")
public class StationWebService {

    private final CarburantDao dao = new CarburantDao();

    // ---------- Stations ----------
    @WebMethod
    public Station saveStation(@WebParam(name = "station") Station s) { return dao.saveStation(s); }

    @WebMethod
    public List<Station> getStations() { return dao.findStations(); }

    @WebMethod
    public boolean deleteStation(@WebParam(name = "id") Long id) { return dao.deleteStation(id); }

    // ---------- Carburants ----------
    @WebMethod
    public Carburant saveCarburant(@WebParam(name = "carburant") Carburant c) { return dao.saveCarburant(c); }

    @WebMethod
    public List<Carburant> getCarburants() { return dao.findCarburants(); }

    @WebMethod
    public boolean deleteCarburant(@WebParam(name = "id") Long id) { return dao.deleteCarburant(id); }

    // ---------- Prix journaliers ----------
    @WebMethod
    public HistoCarb setPrix(@WebParam(name = "stationId") Long stationId,
                             @WebParam(name = "carburantId") Long carburantId,
                             @WebParam(name = "date") String date,
                             @WebParam(name = "prix") double prix) {
        return dao.setPrix(stationId, carburantId, date, prix);
    }

    @WebMethod
    public List<PrixDTO> getPrix(@WebParam(name = "nomStation") String nomStation,
                                 @WebParam(name = "date") String date) {
        return dao.getPrix(nomStation, date);
    }
}