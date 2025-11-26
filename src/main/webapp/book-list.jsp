<%@ page import="java.util.List" %>
<%@ page import="model.Book" %>
<html>
<head><title>Library Management System</title></head>
<body>
<h2>Books</h2>
<a href="BookServlet?action=new">Add New Book</a>
<table border="1">
    <tr>
        <th>ID</th><th>Title</th><th>Author</th><th>Category</th><th>Status</th><th>Actions</th>
    </tr>
    <%
        List<Book> listBook = (List<Book>) request.getAttribute("listBook");
        if (listBook != null) for (Book b : listBook) {
    %>
    <tr>
        <td><%= b.getId() %></td>
        <td><%= b.getTitle() %></td>
        <td><%= b.getAuthor() %></td>
        <td><%= b.getCategory() %></td>
        <td><%= b.getStatus() %></td>
        <td>
            <a href="BookServlet?action=edit&id=<%= b.getId() %>">Edit</a> |
            <a href="BookServlet?action=delete&id=<%= b.getId() %>"
               onclick="return confirm('Delete this book?');">Delete</a>
        </td>
    </tr>
    <%
        }
    %>
</table>
</body>
</html>
