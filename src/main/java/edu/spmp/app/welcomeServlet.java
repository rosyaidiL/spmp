package edu.spmp.app;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class welcomeServlet
 */
@WebServlet("/welcome")
public class welcomeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public welcomeServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession(false);
		if(session == null || session.getAttribute("username") == null ) {
			response.sendRedirect("error");
			
		}
		
        response.setContentType("text/html;charset=UTF-8");
        
        // PrintWriter to write HTML output
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>SPMP - Welcome</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background: #f9f9f9; text-align: center; }");
        out.println("h1 { color: #2c3e50; }");
        out.println("p { color: #555; }");
        out.println("table { margin: 40px auto; border-spacing: 20px; }");
        out.println("td { background: #fff; padding: 30px; border-radius: 10px; box-shadow: 0 3px 6px rgba(0,0,0,0.2); }");
        out.println("td a { text-decoration: none; color: #333; font-weight: bold; font-size: 16px; display: block; }");
        out.println("td:hover { background: #f1f1f1; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Selamat Datang ke Sistem SPMP!</h1>");
        out.println("<p>Anda telah berjaya akses <b>Welcome</b>.</p>");
        
        // Menu table
     // Menu table
        out.println("<table>");
        out.println("<tr>");
        out.println("<td>");
        out.println("  <a href='logOut'>");
        out.println("  <img src='http://spmp.pmu.edu.my/utama_files/hhp.png' width='100'><br>");
        out.println("    Hal Ehwal Pelajar");
        out.println("  </a>");
        out.println("</td>");
        
        out.println("<td>");
        out.println("  <a href='error'>");
        out.println("    <img src='http://spmp.pmu.edu.my/utama_files/daftar.png' width='100'><br>");
        out.println("    Daftar Kursus");
        out.println("  </a>");
        out.println("</td>");
        
        out.println("<td>");
        out.println("  <a href='error'>");
        out.println("    <img src='http://spmp.pmu.edu.my/utama_files/upli.png' width='100'><br>");
        out.println("    Latihan Industri");
        out.println("  </a>");
        out.println("</td>");
        
        out.println("<td>");
        out.println("  <a href='error'>");
        out.println("    <img src='http://spmp.pmu.edu.my/utama_files/kamsis.png' width='100'><br>");
        out.println("    Pengurusan Asrama");
        out.println("  </a>");
        out.println("</td>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td>");
        out.println("  <a href='error'>");
        out.println("    <img src='http://spmp.pmu.edu.my/utama_files/exam.png' width='100'><br>");
        out.println("    Peperiksaan");
        out.println("  </a>");
        out.println("</td>");
        
        out.println("<td>");
        out.println("  <a href='error'>");
        out.println("    <img src='http://spmp.pmu.edu.my/utama_files/koko.png' width='100'><br>");
        out.println("    Ko Kurikulum");
        out.println("  </a>");
        out.println("</td>");
        
        out.println("<td>");
        out.println("  <a href='error'>");
        out.println("    <img src='http://spmp.pmu.edu.my/utama_files/kaunselor.png' width='100'><br>");
        out.println("    Kaunseling");
        out.println("  </a>");
        out.println("</td>");
        
        out.println("<td>");
        out.println("  <a href='error'>");
        out.println("    <img src='http://spmp.pmu.edu.my/utama_files/ipad.png' width='100'><br>");
        out.println("    Penasihat Akademik");
        out.println("  </a>");
        out.println("</td>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td colspan='4'>");
        out.println("  <a href='error'>");
        out.println("    <img src='http://spmp.pmu.edu.my/utama_files/esolms.png' width='100'><br>");
        out.println("    iSOLMS");
        out.println("  </a>");
        out.println("</td>");
        out.println("</tr>");
        out.println("</table>");
        
        out.println("<a href ='logOut'>LOG OUT</a>");


        out.println("</body>");
        out.println("</html>");
    }
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
