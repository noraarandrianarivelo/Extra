<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="patient.model.Patient" %>
<%@ page import="patient.model.SituationMatrimoniale" %>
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
    List<SituationMatrimoniale> situations =
            (List<SituationMatrimoniale>) request.getAttribute("listeSituationMatrimoniale");
    Patient patient = (Patient) request.getAttribute("patient");
    boolean modification = patient != null;
    Object selectedIdSituation = request.getAttribute("id_situation_matrimoniale");
    if (selectedIdSituation == null && patient != null) {
        selectedIdSituation = String.valueOf(patient.getId_situation_matrimoniale());
    }
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><%= modification ? "Modifier un patient" : "Ajouter un patient" %></title>
</head>
<body>
    <h1><%= modification ? "Modifier le patient" : "Ajouter un nouveau patient" %></h1>

    <%
        String erreur = (String) request.getAttribute("erreur");
        if (erreur != null) {
    %>
        <p role="alert"><%= escapeHtml(erreur) %></p>
    <%
        }
    %>

    <form action="<%= request.getContextPath() %>/<%= modification ? "traitementModificationPatient" : "traitementNouveauPatient" %>" method="post">
        <% if (modification) { %>
            <input type="hidden" name="id" value="<%= patient.getId_patient() %>">
        <% } %>
        <p>
            <label for="nom">Nom</label>
            <input id="nom" name="nom" type="text" maxlength="50" required
                   value="<%= escapeHtml(request.getAttribute("nom") != null ? request.getAttribute("nom") : (patient != null ? patient.getNom() : "")) %>">
        </p>
        <p>
            <label for="prenom">Prénom</label>
            <input id="prenom" name="prenom" type="text" maxlength="50" required
                   value="<%= escapeHtml(request.getAttribute("prenom") != null ? request.getAttribute("prenom") : (patient != null ? patient.getPrenom() : "")) %>">
        </p>
        <p>
            <label for="sexe">Sexe</label>
            <select id="sexe" name="sexe" required>
                <option value="">Choisir</option>
                <option value="M" <% if ("M".equals(request.getAttribute("sexe") != null ? request.getAttribute("sexe") : (patient != null ? patient.getSexe() : null))) { %>selected<% } %>>Masculin</option>
                <option value="F" <% if ("F".equals(request.getAttribute("sexe") != null ? request.getAttribute("sexe") : (patient != null ? patient.getSexe() : null))) { %>selected<% } %>>Féminin</option>
            </select>
        </p>
        <p>
            <label for="domicile">Domicile</label>
            <input id="domicile" name="domicile" type="text" maxlength="100" required
                   value="<%= escapeHtml(request.getAttribute("domicile") != null ? request.getAttribute("domicile") : (patient != null ? patient.getDomicile() : "")) %>">
        </p>
        <p>
            <label for="lieu_naissance">Lieu de naissance</label>
            <input id="lieu_naissance" name="lieu_naissance" type="text" maxlength="50" required
                   value="<%= escapeHtml(request.getAttribute("lieu_naissance") != null ? request.getAttribute("lieu_naissance") : (patient != null ? patient.getLieu_naissance() : "")) %>">
        </p>
        <p>
            <label for="date_naissance">Date de naissance</label>
            <input id="date_naissance" name="date_naissance" type="date" required
                   value="<%= escapeHtml(request.getAttribute("date_naissance") != null ? request.getAttribute("date_naissance") : (patient != null ? patient.getDate_naissance() : "")) %>">
        </p>
        <p>
            <label for="id_situation_matrimoniale">Situation matrimoniale</label>
            <select id="id_situation_matrimoniale" name="id_situation_matrimoniale" required>
                <option value="">Choisir</option>
                <%
                    if (situations != null) {
                        for (SituationMatrimoniale situation : situations) {
                            String optionIdSituation = String.valueOf(situation.getId_situation_matrimoniale());
                %>
                    <option value="<%= optionIdSituation %>"
                            <% if (optionIdSituation.equals(selectedIdSituation)) { %>selected<% } %>>
                        <%= escapeHtml(situation.getLibelle()) %>
                    </option>
                <%
                        }
                    }
                %>
            </select>
        </p>
        <p>
            <label for="telephone">Téléphone</label>
            <input id="telephone" name="telephone" type="tel" maxlength="15" required
                   value="<%= escapeHtml(request.getAttribute("telephone") != null ? request.getAttribute("telephone") : (patient != null ? patient.getTelephone() : "")) %>">
        </p>
        <button type="submit"><%= modification ? "Enregistrer les modifications" : "Enregistrer le patient" %></button>
    </form>

    <p><a href="<%= request.getContextPath() %>/<%= modification ? "patient?id=" + patient.getId_patient() : "patients" %>">Annuler</a></p>
</body>
</html>
