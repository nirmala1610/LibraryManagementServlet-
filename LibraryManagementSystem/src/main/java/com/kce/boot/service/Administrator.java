package com.kce.boot.service;

import com.kce.boot.bean.BookBean;
import com.kce.boot.dao.BookDAO;

public class Administrator {

	public String addBook(BookBean bookBean) {
		
		if(bookBean==null || bookBean.getBookName().isEmpty() || bookBean.getIsbn().isEmpty() 
				|| (bookBean.getBookType()!=' '
				&& bookBean.getBookType()!='G' && bookBean.getBookType()!='T')
				|| bookBean.getCost()==0 || bookBean.getAuthor() == null || bookBean.getAuthor().getAuthorName().isEmpty()) {
			return "INVALID";
		}
		int res=new BookDAO().createBook(bookBean);
		if(res==1){	
			return "SUCCESS";
		}else {
			return "FAILURE";
		}
	}
	
	public BookBean viewBook(String isbn) {
	    return new BookDAO().fetchBook(isbn);  
	}
}
