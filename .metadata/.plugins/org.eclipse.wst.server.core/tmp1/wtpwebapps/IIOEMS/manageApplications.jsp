<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.*" %>

<%
List<Map<String, Object>> list =
    (List<Map<String, Object>>) request.getAttribute("applications");
%>

<h2>Manage Applications</h2>

<%
if (list != null && !list.isEmpty()) {

    for (Map<String, Object> app : list) {
%>

<div style="background:white; padding:15px; margin:10px; border-radius:10px;">
    <h3><%= app.get("name") %></h3>
    <p>Company: <%= app.get("company") %></p>
    <p>Role: <%= app.get("role") %></p>
    <p>Status: <strong><%= app.get("status") %></strong></p>

    <form action="updateApplicationStatus" method="post">
        <input type="hidden" name="application_id" value="<%= app.get("id") %>">

        <select name="status">
            <option>SHORTLISTED</option>
            <option>REJECTED</option>
            <option>SELECTED</option>
        </select>

        <button type="submit">Update</button>
    </form>
</div>

<%
    }

} else {
%>
    <p>No applications found.</p>
<%
}
%>