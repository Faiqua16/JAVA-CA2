<%@ page import="model.Book" %>
<%
    Book book = (Book) request.getAttribute("book");
    boolean isEdit = (book != null);
%>
<html>
<head><title><%= isEdit ? "Edit Book" : "Add Book" %></title></head>
<body>
<h2><%= isEdit ? "Edit Book" : "Add New Book" %></h2>
<form action="BookServlet" method="get">
    <input type="hidden" name="action" value="<%= isEdit ? "update" : "insert" %>"/>
    <% if (isEdit) { %>
    <input type="hidden" name="id" value="<%= book.getId() %>"/>
    <% } %>
    Title: <input type="text" name="title" value="<%= isEdit ? book.getTitle() : "" %>" required/><br/>
    Author: <input type="text" name="author" value="<%= isEdit ? book.getAuthor() : "" %>" required/><br/>
    Category: <input type="text" name="category" value="<%= isEdit ? book.getCategory() : "" %>"/><br/>
    Status:
    <select name="status">
        <option value="Available"
            <%= isEdit && "Available".equals(book.getStatus()) ? "selected" : "" %>>Available</option>
        <option value="Issued"
            <%= isEdit && "Issued".equals(book.getStatus()) ? "selected" : "" %>>Issued</option>
    </select><br/>
    <input type="submit" value="Save"/>
    <a href="BookServlet?action=list">Cancel</a>
</form>
</body>
</html>
