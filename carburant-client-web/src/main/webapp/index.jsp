<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8"><title>Gestion des carburants</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="/WEB-INF/jsp/nav.jsp"/>
<div class="container mt-4">
  <h2>Gestion des stations et des prix des carburants</h2>
  <p class="text-muted">Client web (Servlets/JSP) du web service JAX-WS.</p>
  <div class="list-group">
    <a class="list-group-item" href="stations">Gérer les stations</a>
    <a class="list-group-item" href="carburants">Gérer les carburants</a>
    <a class="list-group-item" href="prix">Saisir et consulter les prix</a>
  </div>
</div>
</body>
</html>