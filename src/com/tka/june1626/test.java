package com.tka.june1626;
import java.util.Scanner;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		book b[] = new book[10];
		Member m[] = new Member[10];

		int bc = 0;
		int mc = 0;

		while (true) {

			System.out.println("1 Add Book");
			System.out.println("2 View Book");
			System.out.println("3 Register Member");
			System.out.println("4 Issue Book");
			System.out.println("5 Exit");

			int ch = sc.nextInt();

			if (ch == 1) {

				b[bc] = new book();

				System.out.println("Enter Book Id");
				int id = sc.nextInt();
				sc.nextLine();

				System.out.println("Enter Title");
				String t = sc.nextLine();

				System.out.println("Enter Author");
				String a = sc.nextLine();

				b[bc].set(id, t, a);
				bc++;

			}

			else if (ch == 2) {

				for (int i = 0; i < bc; i++) {
					b[i].Display();
				}

			}

			else if (ch == 3) {

				System.out.println("1 Student");
				System.out.println("2 Teacher");

				int type = sc.nextInt();

				System.out.println("Enter Member Id");
				int id = sc.nextInt();
				sc.nextLine();

				System.out.println("Enter Name");
				String n = sc.nextLine();

				if (type == 1) {
					m[mc] = new studentmember();
				} else {
					m[mc] = new teachermember();
				}

				m[mc].set(id, n);
				mc++;

			}

			else if (ch == 4) {

				System.out.println("Enter Book Id");
				int bid = sc.nextInt();

				System.out.println("Enter Member Id");
				int mid = sc.nextInt();

				for (int i = 0; i < bc; i++) {

					if (b[i].bid == bid) {

						for (int j = 0; j < mc; j++) {

							if (m[j].mid == mid) {

								if (b[i].status == false) {
									System.out.println("Book Already Issued");
								}

								else if (m[j].count >= m[j].limit()) {
									System.out.println("Limit Exceeded");
								}

								else {
									b[i].status = false;
									m[j].count++;
									System.out.println("Book Issued");
								}
							}
						}
					}
				}
			}

			else if (ch == 5) {
				System.exit(0);
			}
		}
	}

	}

