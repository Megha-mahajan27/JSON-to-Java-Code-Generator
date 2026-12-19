package com.ai.json_java_generator.model;

import tools.jackson.databind.JsonNode;

public class JsonRequest {

    private String className;
    private String packageName;
    private JsonNode json;

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public JsonNode getJson() {
        return json;
    }

    public void setJson(JsonNode json) {
        this.json = json;
    }
}
