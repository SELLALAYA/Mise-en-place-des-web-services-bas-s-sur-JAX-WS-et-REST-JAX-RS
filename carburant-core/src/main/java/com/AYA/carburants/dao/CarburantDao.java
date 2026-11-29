package com.AYA.carburants.dao;

import com.AYA.carburants.dto.PrixDTO;
import com.AYA.carburants.model.*;

import javax.persistence.*;
import java.util.*;

public class CarburantDao {

    private <T> T merge(T o) {
        EntityManager em = JpaUtil.em();
        try {
            em.getTransaction().begin();
            T r = em.merge(o);
            em.getTransaction().commit();
            return r;
        } finally {
            em.close();
        }
    }

    // ---------- Station ----------
    public Station saveStation(Station s) { return merge(s); }   // ajout et modification

    public List<Station> findStations() {
        EntityManager em = JpaUtil.em();
        try {
            return em.createQuery("SELECT s FROM Station s", Station.class).getResultList();
        } finally {
            em.close();
        }
    }

    public boolean deleteStation(Long id) {
        EntityManager em = JpaUtil.em();
        try {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM HistoCarb h WHERE h.station.id = :id")
                    .setParameter("id", id).executeUpdate();
            Station s = em.find(Station.class, id);
            if (s != null) em.remove(s);
            em.getTransaction().commit();
            return s != null;
        } finally {
            em.close();
        }
    }

    // ---------- Carburant ----------
    public Carburant saveCarburant(Carburant c) { return merge(c); }

    public List<Carburant> findCarburants() {
        EntityManager em = JpaUtil.em();
        try {
            return em.createQuery("SELECT c FROM Carburant c", Carburant.class).getResultList();
        } finally {
            em.close();
        }
    }

    public boolean deleteCarburant(Long id) {
        EntityManager em = JpaUtil.em();
        try {
            em.getTransaction().begin();
            em.createQuery("DELETE FROM HistoCarb h WHERE h.carburant.id = :id")
                    .setParameter("id", id).executeUpdate();
            Carburant c = em.find(Carburant.class, id);
            if (c != null) em.remove(c);
            em.getTransaction().commit();
            return c != null;
        } finally {
            em.close();
        }
    }

    // ---------- Prix journaliers ----------
    public HistoCarb setPrix(Long stationId, Long carburantId, String date, double prix) {
        EntityManager em = JpaUtil.em();
        try {
            em.getTransaction().begin();
            java.sql.Date d = java.sql.Date.valueOf(date);          // format yyyy-MM-dd
            List<HistoCarb> l = em.createQuery(
                            "SELECT h FROM HistoCarb h WHERE h.station.id = :s AND h.carburant.id = :c AND h.datePrix = :d",
                            HistoCarb.class)
                    .setParameter("s", stationId)
                    .setParameter("c", carburantId)
                    .setParameter("d", d, TemporalType.DATE)
                    .getResultList();
            HistoCarb h = l.isEmpty() ? new HistoCarb() : l.get(0);
            h.setStation(em.find(Station.class, stationId));
            h.setCarburant(em.find(Carburant.class, carburantId));
            h.setDatePrix(d);
            h.setPrix(prix);
            h = em.merge(h);
            em.getTransaction().commit();
            return h;
        } finally {
            em.close();
        }
    }

    public List<PrixDTO> getPrix(String nomStation, String date) {
        EntityManager em = JpaUtil.em();
        try {
            List<HistoCarb> l = em.createQuery(
                            "SELECT h FROM HistoCarb h WHERE h.station.nom = :n AND h.datePrix = :d",
                            HistoCarb.class)
                    .setParameter("n", nomStation)
                    .setParameter("d", java.sql.Date.valueOf(date), TemporalType.DATE)
                    .getResultList();
            List<PrixDTO> r = new ArrayList<>();
            for (HistoCarb h : l) r.add(new PrixDTO(h.getCarburant().getNom(), h.getPrix()));
            return r;
        } finally {
            em.close();
        }
    }
}