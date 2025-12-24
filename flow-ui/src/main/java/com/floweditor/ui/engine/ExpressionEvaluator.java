package com.floweditor.ui.engine;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExpressionEvaluator {
    private static final Pattern pattern = Pattern.compile("\\$\\{([^}]+)}");

    public static String evaluate(String input, Map<String, Object> context) {
        Matcher matcher = pattern.matcher(input);
        StringBuffer result = new StringBuffer();

        while (matcher.find()) {
            String key = matcher.group(1);
            Object value = context.getOrDefault(key, "");
            matcher.appendReplacement(result, Matcher.quoteReplacement(value.toString()));
        }

        matcher.appendTail(result);
        return result.toString();
    }

    public static void evaluateMap(Map<String, Object> target, Map<String, Object> context) {
        target.replaceAll((k, v) -> (v instanceof String) ? evaluate((String) v, context) : v);
    }
}
