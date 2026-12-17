<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Budget</title>
    <link rel="stylesheet" href="/style.css">
</head>
<body>
<div class="container">
    <h1>${username}'s Budget</h1>
    <p><a href="/">Create another user</a></p>

    <div class="summary">
        <p>Monthly income: <strong>$<c:out value="${budget.monthlyIncome}"/></strong></p>
        <p>Money assigned: <strong>$<c:out value="${budget.assignedTotal}"/></strong></p>
        <p>Money spent: <strong>$<c:out value="${budget.spentTotal}"/></strong></p>
        <p>Unassigned money: <strong>$<c:out value="${budget.unassigned}"/></strong></p>
        <c:choose>
            <c:when test="${budget.unassigned == 0}">
                <p class="good">Your budget is balanced!</p>
            </c:when>
            <c:when test="${budget.unassigned > 0}">
                <p class="message">You still need to assign some of your income.</p>
            </c:when>
            <c:otherwise>
                <p class="message">You have assigned more than your income.</p>
            </c:otherwise>
        </c:choose>
    </div>

    <h2>Update monthly income</h2>
    <form action="/budget/${username}/income" method="post">
        <input type="number" name="income" min="0.01" step="0.01" value="${user.monthlyIncome}" required>
        <button type="submit">Update income</button>
    </form>

    <h2>Add a budget category</h2>
    <form action="/budget/${username}/category" method="post">
        <label>Category name (example: HOUSING or GROCERIES)</label>
        <input type="text" name="name" maxlength="50" required>
        <label>Amount to assign ($)</label>
        <input type="number" name="amount" min="0" step="0.01" required>
        <button type="submit">Add category</button>
    </form>

    <h2>Add an expense</h2>
    <form action="/budget/${username}/expense" method="post">
        <label>Description</label>
        <input type="text" name="description" maxlength="100" required>
        <label>Amount ($)</label>
        <input type="number" name="amount" min="0.01" step="0.01" required>
        <label>Expense category</label>
        <select name="type">
            <c:forEach items="${types}" var="type">
                <option value="${type}">${type}</option>
            </c:forEach>
        </select>
        <button type="submit">Add expense</button>
    </form>

    <h2>My categories</h2>
    <c:if test="${empty categories}"><p>You have not added any categories yet.</p></c:if>
    <table>
        <tr><th>Category</th><th>Planned</th><th>Spent</th><th>Remaining</th></tr>
        <c:forEach items="${categories}" var="category">
            <tr>
                <td><c:out value="${category.name}"/></td>
                <td>$<c:out value="${category.plannedAmount}"/></td>
                <td>$<c:out value="${category.spentAmount}"/></td>
                <td>$<c:out value="${category.remaining}"/></td>
            </tr>
        </c:forEach>
    </table>

    <h2>My expenses</h2>
    <c:if test="${empty expenses}"><p>No expenses have been entered yet.</p></c:if>
    <table>
        <tr><th>Description</th><th>Category</th><th>Amount</th></tr>
        <c:forEach items="${expenses}" var="expense">
            <tr>
                <td><c:out value="${expense.description}"/></td>
                <td><c:out value="${expense.type}"/></td>
                <td>$<c:out value="${expense.amount}"/></td>
            </tr>
        </c:forEach>
    </table>
</div>
</body>
</html>
