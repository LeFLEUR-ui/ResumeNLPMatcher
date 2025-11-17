package org.server.resumenlpmatcher.helpers;

import java.util.*;
import java.util.stream.Collectors;

public class Tokenizer {

    public static List<String> tokenize(String text) {
        return Arrays.stream(text.toLowerCase().split("\\W+"))
                .filter(t -> !t.isBlank())
                .collect(Collectors.toList());
    }
}
