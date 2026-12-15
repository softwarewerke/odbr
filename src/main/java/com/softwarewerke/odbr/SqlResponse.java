package com.softwarewerke.odbr;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class SqlResponse {

    private List<List<List<Col>>> results = new ArrayList<>();

    public static interface Col {
    }

    @AllArgsConstructor
    @Getter
    public static class ColValue implements Col {

        private String name;
        private String type;
        private Object value;
    }

    @AllArgsConstructor
    @Getter
    public static class ColError implements Col {

        private String error;
    }
}
