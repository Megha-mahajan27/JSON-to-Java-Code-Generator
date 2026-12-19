package com.ai.json_java_generator.Controller;






import java.io.ByteArrayOutputStream;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ai.json_java_generator.Service.JsonGeneratorService;
import com.ai.json_java_generator.model.JsonRequest;
import com.ai.json_java_generator.model.JsonResponse;

@RestController
@RequestMapping("/api/json")
public class JsonGeneratorController {

    private final JsonGeneratorService service;

    public JsonGeneratorController(JsonGeneratorService service) {
        this.service = service;
    }

    @PostMapping("/generate")
    public JsonResponse generate(@RequestBody JsonRequest request)
            throws Exception {

        var result = service.generateCode(
                request.getJson(),
                request.getPackageName(),
                request.getClassName()
        );

        return new JsonResponse(result);
    }

    @PostMapping("/generate/zip")
    public ResponseEntity<byte[]> generateZip(
            @RequestBody JsonRequest request) throws Exception {

        Map<String, String> generatedFiles = service.generateCode(
                request.getJson(),
                request.getPackageName(),
                request.getClassName()
        );

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        try (ZipOutputStream zipOutputStream =
                     new ZipOutputStream(outputStream)) {

            for (Map.Entry<String, String> entry :
                    generatedFiles.entrySet()) {

                ZipEntry zipEntry = new ZipEntry(entry.getKey());

                zipOutputStream.putNextEntry(zipEntry);

                zipOutputStream.write(
                        entry.getValue().getBytes(
                                java.nio.charset.StandardCharsets.UTF_8)
                );

                zipOutputStream.closeEntry();
            }
        }

        byte[] zipBytes = outputStream.toByteArray();

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("application/zip"))
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.attachment()
                                .filename(request.getClassName() + ".zip")
                                .build()
                                .toString()
                )
                .body(zipBytes);
    }
}
