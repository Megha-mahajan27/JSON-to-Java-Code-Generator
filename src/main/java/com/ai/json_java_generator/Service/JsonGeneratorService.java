package com.ai.json_java_generator.Service;





import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import tools.jackson.databind.JsonNode;
import org.springframework.stereotype.Service;

@Service
public class JsonGeneratorService {

    private static final Set<String> JAVA_KEYWORDS = Set.of(
            "abstract", "assert", "boolean", "break", "byte",
            "case", "catch", "char", "class", "const",
            "continue", "default", "do", "double", "else",
            "enum", "extends", "final", "finally", "float",
            "for", "goto", "if", "implements", "import",
            "instanceof", "int", "interface", "long", "native",
            "new", "package", "private", "protected", "public",
            "return", "short", "static", "strictfp", "super",
            "switch", "synchronized", "this", "throw", "throws",
            "transient", "try", "void", "volatile", "while",
            "true", "false", "null", "_", "var", "record",
            "sealed", "permits", "yield", "when"
    );

    public Map<String, String> generateCode(
            JsonNode root,
            String packageName,
            String className) throws Exception {

        if (root == null || !root.isObject()) {
            throw new IllegalArgumentException(
                    "JSON input must be a valid JSON object.");
        }

        validateJavaName(className, "class name");
        validatePackageName(packageName);
        validateFieldNames(root);

        Map<String, String> generatedFiles = new LinkedHashMap<>();

        generateClass(root, packageName, className, generatedFiles);

        return generatedFiles;
    }

    private void validateJavaName(String name, String type) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    type + " cannot be empty.");
        }

        if (!Character.isJavaIdentifierStart(name.charAt(0))) {
            throw new IllegalArgumentException(
                    "Invalid " + type + ": " + name);
        }

        for (int i = 1; i < name.length(); i++) {
            if (!Character.isJavaIdentifierPart(name.charAt(i))) {
                throw new IllegalArgumentException(
                        "Invalid " + type + ": " + name);
            }
        }

        if (JAVA_KEYWORDS.contains(name)) {
            throw new IllegalArgumentException(
                    type + " cannot be a Java keyword: " + name);
        }
    }

    private void validatePackageName(String packageName) {

        if (packageName == null || packageName.isBlank()) {
            throw new IllegalArgumentException(
                    "Package name cannot be empty.");
        }

        String[] parts = packageName.split("\\.", -1);

        for (String part : parts) {
            validateJavaName(part, "package name");
        }
    }

    private void validateFieldNames(JsonNode node) {

        node.properties().forEach(entry -> {

            String fieldName = entry.getKey();
            JsonNode value = entry.getValue();

            validateJavaName(fieldName, "field name");

            if (value.isObject()) {

                validateFieldNames(value);

            } else if (value.isArray()) {

                for (JsonNode item : value) {

                    if (item.isObject()) {
                        validateFieldNames(item);
                    }
                }
            }
        });
    }

    private void generateClass(
            JsonNode root,
            String packageName,
            String className,
            Map<String, String> generatedFiles) {

        StringBuilder code = new StringBuilder();

        code.append("package ")
                .append(packageName)
                .append(";\n\n");

        boolean hasArray = false;

        for (var entry : root.properties()) {
            if (entry.getValue().isArray()) {
                hasArray = true;
                break;
            }
        }

        if (hasArray) {
            code.append("import java.util.List;\n\n");
        }

        code.append("public class ")
                .append(className)
                .append(" {\n");

        // Generate fields
        root.properties().forEach(entry -> {

            String fieldName = entry.getKey();

            String type = getType(
                    entry.getValue(),
                    fieldName
            );

            code.append("    private ")
                    .append(type)
                    .append(" ")
                    .append(fieldName)
                    .append(";\n");
        });

        // Generate getters and setters
        root.properties().forEach(entry -> {

            String fieldName = entry.getKey();

            String type = getType(
                    entry.getValue(),
                    fieldName
            );

            String methodName =
                    Character.toUpperCase(fieldName.charAt(0))
                            + fieldName.substring(1);

            code.append("\n    public ")
                    .append(type)
                    .append(" get")
                    .append(methodName)
                    .append("() {\n")
                    .append("        return ")
                    .append(fieldName)
                    .append(";\n")
                    .append("    }\n");

            code.append("\n    public void set")
                    .append(methodName)
                    .append("(")
                    .append(type)
                    .append(" ")
                    .append(fieldName)
                    .append(") {\n")
                    .append("        this.")
                    .append(fieldName)
                    .append(" = ")
                    .append(fieldName)
                    .append(";\n")
                    .append("    }\n");
        });

        code.append("}\n");

        generatedFiles.put(
                className + ".java",
                code.toString()
        );

        // Generate nested classes
        root.properties().forEach(entry -> {

            JsonNode value = entry.getValue();

            String nestedClassName =
                    Character.toUpperCase(entry.getKey().charAt(0))
                            + entry.getKey().substring(1);

            if (value.isObject()) {

                generateClass(
                        value,
                        packageName,
                        nestedClassName,
                        generatedFiles
                );

            } else if (value.isArray() && value.size() > 0
                    && value.get(0).isObject()) {

                generateClass(
                        value.get(0),
                        packageName,
                        nestedClassName,
                        generatedFiles
                );
            }
        });
    }

    private String getType(JsonNode value, String fieldName) {

        if (value.isNull()) {
            return "Object";
        }

        if (value.isString()) {
            return "String";
        }

        if (value.isInt()) {
            return "Integer";
        }

        if (value.isBoolean()) {
            return "Boolean";
        }

        if (value.isNumber()) {
            return "Double";
        }

        if (value.isArray()) {

            if (value.size() == 0) {
                return "List<Object>";
            }

            JsonNode firstValue = value.get(0);

            return "List<" + getType(firstValue, fieldName) + ">";
        }

        if (value.isObject()) {

            return Character.toUpperCase(fieldName.charAt(0))
                    + fieldName.substring(1);
        }

        return "Object";
    }
}
          