package com.tka.june1626;

public class book {

	int bid;
	String title;
	String author;
	boolean status;

	void set(int id, String t, String a) {
		bid = id;
		title = t;
		author = a;
		status = true;
	}

	void Display() {
		System.out.println("Book Id = " + bid);
		System.out.println("Title = " + title);
		System.out.println("Author = " + author);
		System.out.println("Available = " + status);
	}
}