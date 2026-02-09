package com.kce.boot.servlets;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kce.boot.bean.BookBean;
import com.kce.boot.dao.AuthorDAO;
import com.kce.boot.service.Administrator;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operation=request.getParameter("operations");
		
		if(operation.equals("AddBook")) {
			String result = addBook(request);
			if(result.equals("SUCCESS")) {
				response.sendRedirect("Menu.html");
			}else if(result.equals("INVALID")) {
				response.sendRedirect("Invalid.html");
			}else if(result.equals("FAILURE")) {
				response.sendRedirect("Failure.html");
			}
		}else if(operation.equals("Search")){ 
				String isbn = request.getParameter("isbn"); 
				BookBean bookBean=viewBook(isbn); 
				if(bookBean==null) { 
					response.sendRedirect("Invalid.html"); 
				}else { 
					request.setAttribute("book", bookBean);
			        RequestDispatcher rd = request.getRequestDispatcher("/ViewServlet");
			        rd.forward(request, response);
				}
			}
	}
	
	public String addBook(HttpServletRequest request) {
		
		String isbn=request.getParameter("isbn");
		String bookName=request.getParameter("bookname");
		String bookType=request.getParameter("booktype");
		String author=request.getParameter("author");
		String cost=request.getParameter("cost");
		
		BookBean bookBean=new BookBean();
		bookBean.setIsbn(isbn);
		bookBean.setBookName(bookName);
		bookBean.setBookType(bookType.charAt(0));
		bookBean.setCost(Float.parseFloat(cost));
		bookBean.setAuthor(new AuthorDAO().getAuthor(author));
		
		String result = new Administrator().addBook(bookBean);
		return result;	
		
	}
	
	public BookBean viewBook(String isbn) {
		return new Administrator().viewBook(isbn);	
	}

}
