import io.StudentCsvReader;
import io.MarksCsvReader;
import model.Student;
import model.Mark;
import service.AnalyticsService;
import service.AnalyticsServiceImpl;
import report.ReportFactory;
import report.ReportWriter;

import java.util.List;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		AnalyticsService analytics = new AnalyticsServiceImpl();

		try {
			// Read data once
			List<Student> students = new StudentCsvReader().read("student.csv");
			List<Mark> marks = new MarksCsvReader().read("marks.csv");

			int choice;

			do {
				System.out.println("\n===== ACADEMIC PERFORMANCE ANALYTICS =====");
				System.out.println("1. Calculate Total Marks");
				System.out.println("2. Assign Grades");
				System.out.println("3. Display Rank List");
				System.out.println("4. Generate CSV Report");
				System.out.println("5. Exit");
				System.out.print("Enter your choice: ");

				choice = sc.nextInt();

				switch (choice) {

				case 1:
					analytics.computeTotals(students, marks);
	     			System.out.println("Total marks calculated successfully.");
					break;

				case 2:
					analytics.computeGrades(students);
					System.out.println("Grades assigned successfully.");
					break;

				case 3:
					analytics.rankStudents(students);
					System.out.println("\n--- RANK LIST ---");
					int rank = 1;
					for (Student s : students) {
						System.out.println(rank++ + ". " + s.getName() + " | Total: " + s.getTotalMarks() + " | Grade: "
								+ s.getGrade());
					}
					break;

				case 4:
					ReportWriter writer = ReportFactory.getWriter("csv");
					writer.write(students, "reports/grades.csv");
					System.out.println("Report generated: reports/grades.csv");
					break;

				case 5:
					System.out.println("Exiting application. Thank you!");
					break;

				default:
					System.out.println("Invalid choice. Please try again.");
				}

			} while (choice != 5);

		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}

		sc.close();
	}
}
