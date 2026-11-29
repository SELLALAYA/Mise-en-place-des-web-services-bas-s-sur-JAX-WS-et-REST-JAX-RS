<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8"><title>Stations</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="/WEB-INF/jsp/nav.jsp"/>
<div class="container mt-4">
  <h3>Stations</h3>

  <form method="post" action="stations" class="row g-2 mb-4">
    <input type="hidden" name="id" value="${edit.id}">
    <div class="col"><input class="form-control" name="nom" placeholder="Nom" value="${edit.nom}" required></div>
    <div class="col"><input class="form-control" name="ville" placeholder="Ville" value="${edit.ville}"></div>
    <div class="col"><input class="form-control" name="adresse" placeholder="Adresse" value="${edit.adresse}"></div>
    <div class="col-auto"><button class="btn btn-primary">${empty edit ? 'Ajouter' : 'Modifier'}</button></div>
  </form>

  <table class="table table-bordered">
    <tr><th>ID</th><th>Nom</th><th>Ville</th><th>Adresse</th><th>Actions</th></tr>
    <c:forEach var="s" items="${stations}">
      <tr>
        <td>${s.id}</td><td>${s.nom}</td><td>${s.ville}</td><td>${s.adresse}</td>
        <td>
          <a class="btn btn-sm btn-warning" href="stations?action=edit&id=${s.id}">Modifier</a>
          <a class="btn btn-sm btn-danger" href="stations?action=delete&id=${s.id}"
             onclick="return confirm('Supprimer cette station et ses prix ?')">Supprimer</a>
        </td>
      </tr>
    </c:forEach>
  </table>
</div>
</body>
</html>