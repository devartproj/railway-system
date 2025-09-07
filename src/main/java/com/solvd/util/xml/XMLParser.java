package com.solvd.util.xml;

import java.util.List;

public interface XMLParser<T> {
    List<T> parse(String xmlFilePath);
    void export(List<T> data, String xmlFilePath);
}