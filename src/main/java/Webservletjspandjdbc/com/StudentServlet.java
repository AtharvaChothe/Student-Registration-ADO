package Webservletjspandjdbc.com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/register")
public class StudentServlet extends HttpServlet {
	
	
	ArrayList<Students> list = new ArrayList<>();
	
	public void doGet(HttpServletRequest req ,HttpServletResponse res) throws ServletException, IOException {
		
		try {
			list=StudentsADO.getdata();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		req.setAttribute("s",list);
		req.getRequestDispatcher("View.jsp").forward(req, res);
		
		
	}
	
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		
		int id = Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		String course = req.getParameter("course");
		String gender = req.getParameter("gender");
		
		Students s = new Students(id, name, course, gender);
		list.add(s);
		// call dbinsert() method
		try {
			StudentsADO.insert(s);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		req.setAttribute("s",list);
		req.getRequestDispatcher("Success.jsp").forward(req, res);
		
	}

}
