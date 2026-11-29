<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8"><title>Prix</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="/WEB-INF/jsp/nav.jsp"/>
<div class="container mt-4">

  <c:if test="${not empty message}"><div class="alert alert-success">${message}</div></c:if>
  <c:if test="${not empty erreur}"><div class="alert alert-danger">${erreur}</div></c:if>

  <h3>Saisir le prix du jour</h3>
  <form method="post" action="prix" class="row g-2 mb-5">
    <div class="col">
      <select class="form-select" name="stationId" required>
        <c:forEach var="s" items="${stations}"><option value="${s.id}">${s.nom}</option></c:forEach>
      </select>
    </div>
    <div class="col">
      <select class="form-select" name="carburantId" required>
        <c:forEach var="c" items="${carburants}"><option value="${c.id}">${c.nom}</option></c:forEach>
      </select>
    </div>
    <div class="col"><input class="form-control" type="date" name="date" required></div>
    <div class="col"><input class="form-control" name="prix" placeholder="Prix (DH)" required></div>
    <div class="col-auto"><button class="btn btn-primary">Enregistrer</button></div>
  </form>

  <h3>Consulter les prix (nom_station, date)</h3>
  <form method="get" action="prix" class="row g-2 mb-3">
    <div class="col">
      <select class="form-select" name="station" required>
        <c:forEach var="s" items="${stations}">
          <option value="${s.nom}" ${s.nom == rStation ? 'selected' : ''}>${s.nom}</option>
        </c:forEach>
      </select>
    </div>
    <div class="col"><input class="form-control" type="date" name="date" value="${rDate}" required></div>
    <div class="col-auto"><button class="btn btn-success">Rechercher</button></div>
  </form>

  <c:if test="${not empty rStation}">
    <h5>Prix de « ${rStation} » au ${rDate}</h5>
    <c:choose>
      <c:when test="${empty resultat}"><p class="text-muted">Aucun prix pour cette date.</p></c:when>
      <c:otherwise>
        <table class="table table-bordered w-50">
          <tr><th>Carburant</th><th>Prix (DH)</th></tr>
          <c:forEach var="p" items="${resultat}"><tr><td>${p.carburant}</td><td>${p.prix}</td></tr></c:forEach>
        </table>
      </c:otherwise>
    </c:choose>
  </c:if>
</div>
</body>
</html>