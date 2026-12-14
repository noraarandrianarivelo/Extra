<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="patient.model.Patient" %>
<%@ page import="patient.model.SituationMatrimoniale" %>
<%@ page import="java.util.List" %>
<%!
    private String escapeHtml(Object value) {
        if (value == null) {
            return "";
        }
        return value.toString()
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
%>
<%
    Patient patient = (Patient) request.getAttribute("patient");
    List<SituationMatrimoniale> listeSituationMatrimoniale = (List<SituationMatrimoniale>) request.getAttribute("listeSituationMatrimoniale");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fiche patient</title>
</head>
<body>

    <h1>Fiche Patient</h1>


    <%
        if (patient != null) {
    %>
        <p>Nom: <%= escapeHtml(patient.getNom()) %></p>
        <p>Prénom: <%= escapeHtml(patient.getPrenom()) %></p>
        <p>Sexe: <%= escapeHtml(patient.getSexe()) %></p>
        <p>Domicile: <%= escapeHtml(patient.getDomicile()) %></p>
        <p>Lieu de naissance: <%= escapeHtml(patient.getLieu_naissance()) %></p>
        <p>Date de naissance: <%= escapeHtml(patient.getDate_naissance()) %></p>
        <p>Situation matrimoniale: 
            <%
                if (listeSituationMatrimoniale != null && !listeSituationMatrimoniale.isEmpty()) {
                    for (SituationMatrimoniale situation : listeSituationMatrimoniale) {
                        if (situation.getId_situation_matrimoniale() == patient.getId_situation_matrimoniale()) {
                            out.print(escapeHtml(situation.getLibelle()));
                            break;
                        }
                    }
                } else {
                    out.print("Aucune situation matrimoniale disponible.");
                }
            %>
        </p>
        <p>Téléphone: <%= escapeHtml(patient.getTelephone()) %></p>
        <h2>QR Code</h2>
        
        <img src="http://localhost:8077/patient/<%= patient.getId_patient() %>/qrcode/<%= patient.getId_patient() %>-qrcode.jpg" alt="QR code de <%= escapeHtml(patient.getPrenom()) %> <%= escapeHtml(patient.getNom()) %>" width="300" height="300">


        <p>
            <a href="<%= request.getContextPath() %>/modifierPatient?id=<%= patient.getId_patient() %>">Modifier</a>
        </p>
        <form action="<%= request.getContextPath() %>/supprimerPatient" method="post"
              onsubmit="return confirm('Voulez-vous vraiment supprimer ce patient ?');">
            <input type="hidden" name="id" value="<%= patient.getId_patient() %>">
            <button type="submit">Supprimer</button>
        </form>
    <%
        } else {
    %>
        <p>Aucun patient trouvé.</p>
    <%
        }
    %>

    <p><a href="<%= request.getContextPath() %>/patients">Retour à la liste</a></p>

</body>
</html>