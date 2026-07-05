<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="myBeans.doctor" %>

<!DOCTYPE html>
<html>
<head>
    <title>Doctor Information</title>
    <link rel="stylesheet" type="text/css" href="style.css" />
</head>
<body>
<div class="container">
    <div class="header">
        <h1>Doctor Details</h1>
    </div>

    <div class="doctor-details">
        <%
            doctor doctor = (doctor) request.getAttribute("doctor");

            if (doctor != null) {
        %>
        <p>Name: <%= doctor.getName() %></p>
        <p>Surname: <%= doctor.getSurname() %></p>
        <p>Status:
            <span class="<%= doctor.isActif() ? "status-active" : "status-inactive" %>">
                <%= doctor.isActif() ? "Active" : "Inactive" %>
            </span>
        </p>
        <%
            } else {
                out.println("<p>Doctor information is not available.</p>");
            }
        %>
    </div>
</div>
</body>
</html>