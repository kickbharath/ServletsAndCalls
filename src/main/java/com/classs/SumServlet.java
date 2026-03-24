package com.classs;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/hey")
public class SumServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException, ServletException
	{
		int a=Integer.parseInt(req.getParameter("num1"));
		int b=Integer.parseInt(req.getParameter("num2"));
		int k=a+b;
		
//		req.setAttribute("k", k);
//		RequestDispatcher rd=req.getRequestDispatcher("sq");
//		rd.forward(req, res);
		
//		res.sendRedirect("sq?k=5"); //URL Rewriting
		
//		HttpSession session=req.getSession();				//Session
//		session.setAttribute("k", k);
//		res.sendRedirect("sq");
		
		Cookie cook=new Cookie("k",k+"");					//Cookies
		res.addCookie(cook);
		res.sendRedirect("sq");
		
		System.out.println(k);
		PrintWriter out=res.getWriter();
		out.print("Sum is " + k);
	}

}
