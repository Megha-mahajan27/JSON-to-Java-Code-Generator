package com.ai.json_java_generator.model;




import java.util.Map;

public class JsonResponse {

    private String status;
    private Map<String, String> generatedFiles;

    public JsonResponse(Map<String, String> generatedFiles) {
        this.status = "success";
        this.generatedFiles = generatedFiles;
    }

    public String getStatus() {
        return status;
    }

    public Map<String, String> getGeneratedFiles() {
        return generatedFiles;
    }

    public void setGeneratedFiles(Map<String, String> generatedFiles) {
        this.generatedFiles = generatedFiles;
    }
}
