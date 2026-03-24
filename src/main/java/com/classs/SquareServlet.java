package com.classs;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class SquareServlet extends HttpServlet{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException
	{
//		int k=(int) req.getAttribute("k");

//		PrintWriter out=res.getWriter();
//		out.print("The Square of " + k + " is " + k*k);
		
//		int k=Integer.parseInt( req.getParameter("k"));
//		k = k *k;
		
//		HttpSession session=req.getSession();			//Session
//		int k=(int) session.getAttribute("k");
//		k = k *k;
		
		int k=0;
		Cookie cook[]=req.getCookies();
		for(Cookie c:cook)
		{
			if(c.getName().equals("k"))
			{
				k=Integer.parseInt(c.getValue());
				k=k*k;
			}
		}

		PrintWriter out=res.getWriter();
		out.print("sqare is " + k);
	}
}
