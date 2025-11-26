
	package servlet;
	import dao.BookDAO;
	import model.Book;
	import javax.servlet.*;
	import javax.servlet.annotation.WebServlet;
	import javax.servlet.http.*;
	import java.io.IOException;
	import java.sql.SQLException;
	import java.util.List;

	@WebServlet("/BookServlet")
	public class BookServelet extends HttpServlet {
	    private BookDAO bookDAO;
	    public void init() { bookDAO = new BookDAO(); }
	    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {
	        String action = request.getParameter("action");
	        if (action == null) action = "list";
	        try {
	            switch (action) {
	                case "new":
	                    showNewForm(request, response); break;
	                case "insert":
	                    insertBook(request, response); break;
	                case "delete":
	                    deleteBook(request, response); break;
	                case "edit":
	                    showEditForm(request, response); break;
	                case "update":
	                    updateBook(request, response); break;
	                default:
	                    listBooks(request, response); break;
	            }
	        } catch (SQLException e) { throw new ServletException(e); }
	    }

	    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException { doGet(request, response); }

	    private void listBooks(HttpServletRequest request, HttpServletResponse response)
	            throws SQLException, IOException, ServletException {
	        List<Book> listBook = bookDAO.listAllBooks();
	        request.setAttribute("listBook", listBook);
	        RequestDispatcher dispatcher = request.getRequestDispatcher("book-list.jsp");
	        dispatcher.forward(request, response);
	    }
	    private void showNewForm(HttpServletRequest request, HttpServletResponse response)
	            throws ServletException, IOException {
	        RequestDispatcher dispatcher = request.getRequestDispatcher("book-form.jsp");
	        dispatcher.forward(request, response);
	    }
	    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
	            throws SQLException, ServletException, IOException {
	        int id = Integer.parseInt(request.getParameter("id"));
	        Book existingBook = bookDAO.getBook(id);
	        RequestDispatcher dispatcher = request.getRequestDispatcher("book-form.jsp");
	        request.setAttribute("book", existingBook);
	        dispatcher.forward(request, response);
	    }
	    private void insertBook(HttpServletRequest request, HttpServletResponse response)
	            throws SQLException, IOException {
	        String title = request.getParameter("title");
	        String author = request.getParameter("author");
	        String category = request.getParameter("category");
	        String status = request.getParameter("status");
	        Book newBook = new Book(title, author, category, status);
	        bookDAO.insertBook(newBook);
	        response.sendRedirect("BookServlet?action=list");
	    }
	    private void updateBook(HttpServletRequest request, HttpServletResponse response)
	            throws SQLException, IOException {
	        int id = Integer.parseInt(request.getParameter("id"));
	        String title = request.getParameter("title");
	        String author = request.getParameter("author");
	        String category = request.getParameter("category");
	        String status = request.getParameter("status");
	        Book book = new Book(id, title, author, category, status);
	        bookDAO.updateBook(book);
	        response.sendRedirect("BookServlet?action=list");
	    }
	    private void deleteBook(HttpServletRequest request, HttpServletResponse response)
	            throws SQLException, IOException {
	        int id = Integer.parseInt(request.getParameter("id"));
	        bookDAO.deleteBook(id);
	        response.sendRedirect("BookServlet?action=list");
	    }
	}


