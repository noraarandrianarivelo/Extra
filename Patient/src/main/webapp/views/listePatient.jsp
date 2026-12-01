<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="patient.model.Patient" %>
<%
    List<Patient> patients = (List<Patient>) request.getAttribute("patients");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste des patients</title>
</head>
<body>
    <h1>Bonjour de liste.jsp</h1>

    <p>Voici la liste des patients</p>
    <p><a href="<%= request.getContextPath() %>/nouveauPatient">Ajouter un patient</a></p>
    <%
        String message = (String) request.getAttribute("message");
        if (message != null) {
    %>
        <p role="status"><%= message %></p>
    <%
        }
    %>

    <table border="1" cellpadding="8" cellspacing="0">
        <thead>
            <tr>
                <th>Nom</th>
                <th>Prénom</th>
                <th>Sexe</th>
                <th>Téléphone</th>
            </tr>
        </thead>
        <tbody>
            <%
                if (patients != null && !patients.isEmpty()) {
                    for (Patient patient : patients) {
            %>
                        <tr onclick="window.location.href='<%= request.getContextPath() %>/patient?id=<%= patient.getId_patient() %>'" style="cursor: pointer;">
                            <td><%= patient.getNom() %></td>
                            <td><%= patient.getPrenom() %></td>
                            <td><%= patient.getSexe() %></td>
                            <td><%= patient.getTelephone() %></td>
                        </tr>
            <%
                    }
                } else {
            %>
                    <tr>
                        <td colspan="4">Aucune donnée de patient disponible.</td>
                    </tr>
            <%
                }
            %>
        </tbody>
    </table>

</body>
</html>