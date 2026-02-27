<%@ page import="java.util.*, beans.Task" %>
<%
List<Task> list = (List<Task>) request.getAttribute("taskList");
%>
<!DOCTYPE html>
<html>
<head>
    <title>My Tasks</title>
</head>
<body>
    <h2>My Tasks</h2>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>Task Name</th>
            <th>Date</th>
            <th>Status</th>
        </tr>
        <%
        for(Task t : list) {
        %>
        <tr>
            <td><%= t.getTaskId() %></td>
            <td><%= t.getTaskName() %></td>
            <td><%= t.getTaskDate() %></td>
            <td><%= t.getTaskStatus() == 3 ? "Completed" : "Pending" %></td>
        </tr>
        <%
        }
        %>
    </table>
</body>
</html>
