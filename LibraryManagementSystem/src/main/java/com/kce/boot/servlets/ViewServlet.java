package com.kce.boot.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kce.boot.bean.BookBean;

@WebServlet("/ViewServlet")
public class ViewServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		BookBean bookBean = (BookBean) request.getAttribute("book");
		out.print("<html><body>");
		out.print("Book details</br>");
		out.print("</br>BooK title : " + bookBean.getBookName());
		out.print("</br>Book type : " + bookBean.getBookType());
		out.print("</br>Author Name: " + bookBean.getAuthor().getAuthorName());
		out.print("</br>Author contact : " + bookBean.getAuthor().getContactNo());
		out.print("</br>Book ISBN : " + bookBean.getIsbn());
		out.print("</br>Cost: " + bookBean.getCost());
		out.print("</body></html>");
	}
}
