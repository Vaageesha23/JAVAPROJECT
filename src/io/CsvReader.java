package io;

import java.util.List;

public abstract class CsvReader<T> {
    public abstract List<T> read(String path) throws Exception;
}
