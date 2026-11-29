<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
  <meta charset="UTF-8"><title>Carburants</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="/WEB-INF/jsp/nav.jsp"/>
<div class="container mt-4">
  <h3>Carburants</h3>

  <form method="post" action="carburants" class="row g-2 mb-4">
    <input type="hidden" name="id" value="${edit.id}">
    <div class="col"><input class="form-control" name="nom" placeholder="Nom" value="${edit.nom}" required></div>
    <div class="col"><input class="form-control" name="description" placeholder="Description" value="${edit.description}"></div>
    <div class="col-auto"><button class="btn btn-primary">${empty edit ? 'Ajouter' : 'Modifier'}</button></div>
  </form>

  <table class="table table-bordered">
    <tr><th>ID</th><th>Nom</th><th>Description</th><th>Actions</th></tr>
    <c:forEach var="c" items="${carburants}">
      <tr>
        <td>${c.id}</td><td>${c.nom}</td><td>${c.description}</td>
        <td>
          <a class="btn btn-sm btn-warning" href="carburants?action=edit&id=${c.id}">Modifier</a>
          <a class="btn btn-sm btn-danger" href="carburants?action=delete&id=${c.id}"
             onclick="return confirm('Supprimer ce carburant et ses prix ?')">Supprimer</a>
        </td>
      </tr>
    </c:forEach>
  </table>
</div>
</body>
</html>