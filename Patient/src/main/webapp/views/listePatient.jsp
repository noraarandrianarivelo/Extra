<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="patient.model.Patient" %>
<%
    List<Patient> patients = (List<Patient>) request.getAttribute("patients");
%>


<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste</title>
</head>
<body>
    <h1>Bonjour de liste.jsp</h1>

    <p>Voici la liste des patients</p>
    <%
        if (patients != null && !patients.isEmpty()) {
            for (Patient patient : patients) {
                out.println("<p>" + patient.getId_patient() + " - " + patient.getNom() + " - " + patient.getPrenom() + "</p>");
            }
        } else {
            out.println("<p>Aucune donnée de patient disponible.</p>");
        }
    %>
    
</body>
</html>