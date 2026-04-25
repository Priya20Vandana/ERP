<%@ page contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.*" %>

<%
List<Map<String, Object>> list =
    (List<Map<String, Object>>) request.getAttribute("applications");
%>

<h2>My Applications</h2>

<%
if (list != null && !list.isEmpty()) {

    for (Map<String, Object> app : list) {
%>

<div style="background:white; padding:15px; margin:10px; border-radius:10px;">
    <h3><%= app.get("company") %></h3>
    <p>Role: <%= app.get("role") %></p>
    <p>Status: <strong><%= app.get("status") %></strong></p>
</div>

<%
    }

} else {
%>
    <p>No applications found.</p>
<%
}
%>