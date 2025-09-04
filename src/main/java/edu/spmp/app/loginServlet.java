package edu.spmp.app;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;
import java.util.ResourceBundle;

/**
 * Servlet implementation class loginServlet
 */
@WebServlet("/login")
public class loginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private static final String WELCOME_PAGE = "welcome";
    private static final String ERROR_MESSAGE = "ID atau Kata Laluan salah!";

       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public loginServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		response.setContentType("text/html;charset=UTF-8");
		response.setHeader("Content-Language","fr");
		PrintWriter out = response.getWriter();
		
		out.println("<!DOCTYPE html>");
		out.println("<html>");
		out.println("<head>");
		out.println("<title>SPMP</title>");
		out.println("<style>");
		out.println("table { margin: 20px auto; border-collapse: collapse; }");
		out.println("td { padding: 8px 12px; }");
		out.println("h1, p { text-align: center; }");
		out.println("</style>");
		out.println("</head>");
		out.println("<body>");
		out.println("<h1>SPMP PMU</h1>");
		
		
		Locale locale =request.getLocale();
		ResourceBundle messages = ResourceBundle.getBundle("Messages",locale);
		
		out.println("<h1>" + messages.getString("greeting") + "</h1>");
		out.println("<h1>" + messages.getString("goodbye") + "</h1>");
		
		
		out.println("<p>" + messages.getString("welcome") + "</p>");
		out.println("<form action = 'login' method='post'>");

		
		out.println("<table border='1'>");
		out.println("<tr>");
		out.println("<td><label>No. KP:</label></td>");
		out.println("<td><input name='username' type='type' required></td>");
		out.println("</tr>");
		out.println("<tr>");
		out.println("<td><label>Kata Laluan:</label></td>");
		out.println("<td>");
		out.println("<input name='password' type='text' required>");
		out.println("<button type='submit'>Login Pengguna</button>");
		out.println("</td>");
		out.println("</tr>");
		out.println("<tr>");
		out.println("<td colspan='2' style='text-align:center;'>");
		out.println("<p>Makluman: Pelajar adalah diminta untuk menggunakan No.KP dan No.Pendaftaran untuk login ke portal ini. Bagi para pensyarah/staf, sila gunakan no.kpb dan katalaluan masing-masing. Sebarang masalah, sila majukan kepada administrator.</p>");
		out.println("</td>");
		out.println("</tr>");
		out.println("</table>");
		out.println("</form>");

		

		out.println("</body>");
		out.println("</html>");

		

	}
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		
		String userString = request.getParameter("username");
		String passString = request.getParameter("password");
		
		String VALIDuserString = "1";
		String VALIDpassString = "2";
		
		if(userString.equals(VALIDuserString) && passString.equals(VALIDpassString)) {
				HttpSession session = request.getSession();
				session.setAttribute("username", VALIDuserString);
	

	            response.sendRedirect(WELCOME_PAGE);
	        } else {
	           
	            request.setAttribute("error", ERROR_MESSAGE);

	           
	            doGet(request, response);
		}
			
		}
	

}
