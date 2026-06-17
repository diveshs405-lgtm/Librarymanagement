package com.tka.june1626;

public class Member {
	int mid;
	String name;
	int count;

	void set(int id, String n) {
		mid = id;
		name = n;
		count = 0;
	}

	int limit() {
		return 0;
	}

	void Display() {
		System.out.println("Member Id = " + mid);
		System.out.println("Name = " + name);
	}
}

