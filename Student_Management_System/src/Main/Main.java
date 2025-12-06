package Main;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void menu() {
		System.out.println("\n1. Add New Student");
		System.out.println("2. View All Students");
		System.out.println("3. Update Existing Student");
		System.out.println("4. Delete Existing Student");
		System.out.println("5. Exit");
		System.out.print("Enter Your Choice : ");
	}

	public static void main(String[] args) {

		ArrayList<Students> students = new ArrayList<>();
		students.add(new Students(101, "Rahul Sharma", "Pune, Maharashtra", "FY BCA", "12-05-2004", "M"));
		students.add(new Students(102, "Priya Patil", "Kolhapur, Maharashtra", "SY BCA", "23-08-2003", "F"));
		students.add(new Students(103, "Amit Verma", "Indore, Madhya Pradesh", "FY BSc", "15-01-2005", "M"));
		students.add(new Students(104, "Sneha Iyer", "Chennai, Tamil Nadu", "TY BCA", "09-11-2002", "F"));
		students.add(new Students(105, "Karan Singh", "Jaipur, Rajasthan", "SY BCom", "30-03-2004", "M"));

		Scanner sc = new Scanner(System.in);
		int ch;

		do {
			menu();
			ch = sc.nextInt();

			switch (ch) {

			// ✅ CASE 1: ADD STUDENT
			case 1:
				sc.nextLine();

				System.out.print("Enter Student Name : ");
				String name = sc.nextLine();

				System.out.print("Enter Address : ");
				String address = sc.nextLine();

				System.out.print("Enter Class : ");
				String studentClass = sc.nextLine();

				System.out.print("Enter DOB (dd-mm-yyyy) : ");
				String dob = sc.nextLine();

				System.out.print("Enter Gender (M/F) : ");
				String gender = sc.next();

				int rno = students.isEmpty() ? 101 : students.get(students.size() - 1).getRno() + 1;

				students.add(new Students(rno, name, address, studentClass, dob, gender));
				System.out.println("✅ Student Added Successfully!");
				break;

			// ✅ CASE 2: VIEW STUDENTS
			case 2:
				if (students.isEmpty()) {
					System.out.println("❌ No students found.");
				} else {
					System.out.println("\n--- Student List ---");
					for (Students s : students) {
					    System.out.println(
					        "Roll No: " + s.getRno() +
					        ", Name: " + s.getName() +
					        ", Address: " + s.getAddress() +
					        ", Class: " + s.getClass1() +
					        ", Gender: " + s.getGender()
					    );
					}

				}
				break;

			// ✅ CASE 3: UPDATE STUDENT
			case 3:
				System.out.print("Enter Roll No to Update : ");
				int urno = sc.nextInt();
				sc.nextLine();

				boolean updated2 = false;

				for (Students s : students) {
					if (s.getRno() == urno) {

						System.out.println("\nWhat do you want to update?");
						System.out.println("1. Name");
						System.out.println("2. Address");
						System.out.println("3. Class");
						System.out.println("4. DOB");
						System.out.println("5. Gender");
						System.out.println("6. Update ALL fields");
						System.out.print("Enter your choice: ");
						int upChoice = sc.nextInt();
						sc.nextLine();

						switch (upChoice) {

						case 1:
							System.out.print("New Name : ");
							s.setName(sc.nextLine());
							System.out.println("✔ Name Updated!");
							break;

						case 2:
							System.out.print("New Address : ");
							s.setAddress(sc.nextLine());
							System.out.println("✔ Address Updated!");
							break;

						case 3:
							System.out.print("New Class : ");
							s.setClass(sc.nextLine());
							System.out.println("✔ Class Updated!");
							break;

						case 4:
							System.out.print("New DOB : ");
							s.setDOB(sc.nextLine());
							System.out.print("New Gender : ");
							s.setGender(sc.next());
							System.out.println("✔ Gender Updated!");
							break;

						case 6:
							System.out.print("New Name : ");
							s.setName(sc.nextLine());

							System.out.print("New Address : ");
							s.setAddress(sc.nextLine());

							System.out.print("New Class : ");
							s.setClass(sc.nextLine());

							System.out.print("New DOB : ");
							s.setDOB(sc.nextLine());

							System.out.print("New Gender : ");
							s.setGender(sc.next());
							System.out.println("✔ All Fields Updated!");
							break;

						default:
							System.out.println("❌ Invalid Choice!");
						}

						updated2 = true;
						break;
					}
				}

				if (!updated2)
					System.out.println("❌ Student Not Found.");

				break;

			// ✅ CASE 4: DELETE STUDENT
			case 4:
				System.out.print("Enter Roll No to Delete : ");
				int drno = sc.nextInt();

				boolean deleted = false;

				for (int i = 0; i < students.size(); i++) {
					if (students.get(i).getRno() == drno) {
						students.remove(i);
						deleted = true;
						System.out.println("✅ Student Deleted!");
						break;
					}
				}

				if (!deleted)
					System.out.println("❌ Student Not Found.");
				break;

			// ✅ CASE 5: EXIT
			case 5:
				System.out.println("👋 Exiting Program...");
				break;

			default:
				System.out.println("❌ Invalid Choice!");
			}

		} while (ch != 5);

		sc.close();
	}
}
