package com.resume.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class OllamaService {

    private final RestTemplate restTemplate = new RestTemplate();

    public String analyzeResume(String jobDescription,
                                String resumeText) {

        String prompt = """
You are an HR Resume Screening AI.

Analyze the resume against the job description.

Return STRICTLY in this format:

Score: <number>

Missing Skills:
- skill1
- skill2

Suggestions:
- suggestion1
- suggestion2

Job Description:
%s

Resume:
%s
""".formatted(jobDescription, resumeText);
        Map<String, Object> request = Map.of(
                "model", "llama3",
                "prompt", prompt,
                "stream", false
        );

        ResponseEntity<Map> response =
                restTemplate.postForEntity(
                        "http://localhost:11434/api/generate",
                        request,
                        Map.class);

        return response.getBody().get("response").toString();
    }
}