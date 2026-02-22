<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:useBean id="produit" class="model.ProduitBean" scope="request" />

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
  <title>Gestion Produits</title>
</head>
<body>
   <h2>Liste des Produits</h2>

<!-- Affichage erreur -->
<c:if test="${not empty erreur}">
    <p style="color:red;"><c:out value="${erreur}" /></p>
</c:if>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Prix</th>
        <th>Action</th>
    </tr>
      <c:forEach var="p" items="${listeProduits}">
        <tr>
            <td><c:out value="${p.idProduit}" /></td>
            <td><c:out value="${p.nomProduit}" /></td>
            <td><c:out value="${p.prixProduit}" /></td>
            <td>
                <form action="GestionProduits" method="post">
                    <input type="hidden" name="idProduit" value="${p.idProduit}" />
                    <input type="hidden" name="action" value="supprimer" />
                    <input type="submit" value="Supprimer" />
                </form>
            </td>
        </tr>
    </c:forEach>
</table>
    <hr>

<h3>Ajouter un Produit</h3>

<form action="GestionProduits" method="post">
    ID : <input type="number" name="idProduit" required><br><br>
    Nom : <input type="text" name="nomProduit" required><br><br>
    Prix : <input type="number" step="0.01" name="prixProduit" required><br><br>
    <input type="hidden" name="action" value="ajouter" />
    <input type="submit" value="Ajouter" />
</form>

</body>
</html>