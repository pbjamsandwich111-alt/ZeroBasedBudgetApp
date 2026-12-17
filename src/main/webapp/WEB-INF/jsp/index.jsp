<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Zero-Based Budget App</title>
    <link rel="stylesheet" href="/style.css">
</head>
<body>
<div class="container">
    <h1>Zero-Based Budget App</h1>
    <p>Give every dollar a job. Create a budget to get started.</p>
    <% if (request.getAttribute("message") != null) { %>
        <p class="message"><%= request.getAttribute("message") %></p>
    <% } %>
    <form action="/create-user" method="post">
        <label>Choose a username</label>
        <input type="text" name="username" maxlength="50" required>
        <label>Monthly income ($)</label>
        <input type="number" name="income" min="0.01" step="0.01" required>
        <button type="submit">Create my budget</button>
    </form>
</div>
</body>
</html>
