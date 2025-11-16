package com.tnsif.day7.Assingnment;

public class Executor {

	public static void main(String[] args) {
		Shopping clothes=new Clothing();
		Shopping books=new BookStore();
		Shopping appliances=new HomeAppliances();

		clothes.order();
		books.order();
		appliances.order();
			
	}

}
