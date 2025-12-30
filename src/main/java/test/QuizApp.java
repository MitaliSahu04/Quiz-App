package test;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.Servlet;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/quiz")
public class QuizApp implements Servlet {

	@Override
	public void destroy() {
		// TODO Auto-generated method stub

	}

	@Override
	public ServletConfig getServletConfig() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getServletInfo() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void init(ServletConfig arg0) throws ServletException {
		// TODO Auto-generated method stub

	}

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {

		int obtainedMarks = 0, totalMarks = 10;
		PrintWriter pw = res.getWriter();

//		String name = req.getParameter("cname");
		String q1 = req.getParameter("q1");
		String q2 = req.getParameter("q2");
		String q3 = req.getParameter("q3");
		String q4 = req.getParameter("q4");
		String q5 = req.getParameter("q5");
		String q6 = req.getParameter("q6");
		String q7 = req.getParameter("q7");
		String q8 = req.getParameter("q8");
		String q9 = req.getParameter("q9");
		String q10 = req.getParameter("q10");
		if (q1.equalsIgnoreCase("JAX-RS"))
			obtainedMarks++;
		if (q2.equalsIgnoreCase("c"))
			obtainedMarks++;
		if (q3.equalsIgnoreCase("c"))
			obtainedMarks++;
		if (q4.equalsIgnoreCase("c"))
			obtainedMarks++;
		if (q5.equalsIgnoreCase("c"))
			obtainedMarks++;
		if (q6.equalsIgnoreCase("b"))
			obtainedMarks++;
		if (q7.equalsIgnoreCase("b"))
			obtainedMarks++;
		if (q8.equalsIgnoreCase("b"))
			obtainedMarks++;
		if (q9.equalsIgnoreCase("d"))
			obtainedMarks++;
		if (q10.equalsIgnoreCase("c"))
			obtainedMarks++;

		//pw.println("Candidate Name:" + name);
		pw.println("<h1>Candidate obtained Marks:" + obtainedMarks+"<h1>");
		pw.println("Total Marks:" + totalMarks);
	}

}
