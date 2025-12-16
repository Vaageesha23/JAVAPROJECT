package io;

import model.Mark;

import java.nio.file.*;
import java.util.*;

public class MarksCsvReader extends CsvReader<Mark> {

    @Override
    public List<Mark> read(String path) throws Exception {
        List<Mark> marks = new ArrayList<>();

        for (String line : Files.readAllLines(Paths.get(path))) {
            String[] parts = line.split(",");
            marks.add(new Mark(parts[0], parts[1], Double.parseDouble(parts[2])));
        }

        return marks;
    }
}
