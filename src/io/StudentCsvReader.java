package io;

import model.Student;

import java.nio.file.*;
import java.util.*;

public class StudentCsvReader extends CsvReader<Student> {

	@Override
	public List<Student> read(String path) throws Exception {
		List<Student> students = new ArrayList<>();

		for (String line : Files.readAllLines(Paths.get(path))) {
			String[] parts = line.split(",");
			students.add(new Student(parts[0], parts[1]));
		}

		return students;
	}
}
