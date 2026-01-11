<%@ page language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<html>
<body>
<h2>Bike List</h2>
<table border="1">
<tr>
    <th>Name</th>
    <th>Model</th>
    <th>Color</th>
</tr>
<c:forEach items="${bikes}" var="bike">
<tr>
    <td>${bike.bikeName}</td>
    <td>${bike.bikeModel}</td>
    <td>${bike.bikeColor}</td>
</tr>
</c:forEach>
</table>
</body>
</html>
