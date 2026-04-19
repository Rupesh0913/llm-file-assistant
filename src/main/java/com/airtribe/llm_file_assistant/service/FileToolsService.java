package com.airtribe.llm_file_assistant.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

@Service
@Slf4j
public class FileToolsService {

    @Tool(description = "Read content from a file using filepath")
    public Map<String, Object> readFile(String filePath){

        Map<String, Object> result = new HashMap<>();

        try{
            Path path = Paths.get(filePath);
            if (!Files.exists(path)) {
                result.put("success", false);
                result.put("error", "File not found");
                return result;
            }
            String content = Files.readString(path);

            result.put("success", true);
            result.put("content", content);
            result.put("filename", path.getFileName().toString());
            result.put("size", Files.size(path));

        }catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }

        return result;
    }

    @Tool(description = "List all files in a directory")
    public List<Map<String, Object>> listFiles(String directory) {
        List<Map<String, Object>> filesList = new ArrayList<>();

        try (Stream<Path> paths = Files.list(Paths.get(directory))) {

            paths.filter(Files::isRegularFile)
                    .forEach(path -> {
                        try {
                            Map<String, Object> file = new HashMap<>();
                            file.put("name", path.getFileName().toString());
                            file.put("size", Files.size(path));
                            file.put("path", path.toString());

                            filesList.add(file);
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    });

        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", e.getMessage());
            filesList.add(error);
        }

        return filesList;
    }

    @Tool(description = "Write content to a file")
    public Map<String, Object> writeFile(String filepath, String content) {
        Map<String, Object> result = new HashMap<>();

        try {
            Path path = Paths.get(filepath);

            Files.createDirectories(path.getParent());
            Files.writeString(path, content);

            result.put("success", true);
            result.put("message", "File created successfully");

        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }

        return result;
    }

    @Tool(description = "Search keyword in file and return matching context")
    public Map<String, Object> searchInFile(String filepath, String keyword) {
        Map<String, Object> result = new HashMap<>();

        try {
            String content = Files.readString(Paths.get(filepath));
            String lowerContent = content.toLowerCase();
            String lowerKeyword = keyword.toLowerCase();

            List<String> matches = new ArrayList<>();
            int index = lowerContent.indexOf(lowerKeyword);

            while (index != -1) {
                int start = Math.max(0, index - 20);
                int end = Math.min(content.length(), index + 20);

                matches.add(content.substring(start, end));

                index = lowerContent.indexOf(lowerKeyword, index + 1);
            }

            result.put("success", true);
            result.put("count", matches.size());
            result.put("matches", matches);

        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }

        return result;
    }
}
