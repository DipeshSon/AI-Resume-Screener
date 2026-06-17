package com.resume.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.resume.dto.ScreeningResult;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AIService {

    private final ChatClient chatClient;
    private final ObjectMapper objectMapper;

    public AIService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
        this.objectMapper = new ObjectMapper();
    }

    public ScreeningResult analyzeResume(
            String jobDescription,
            String resumeText) {

        String prompt = """
You are an ATS Resume Screening System.

Compare the Job Description and Resume.

Return ONLY valid JSON.

Rules:
1. score must be an integer between 0 and 100.
2. score represents percentage match.
3. missingSkills must contain missing technologies separated by commas.
4. suggestions must contain improvement suggestions.
5. Do not return explanations.
6. Do not return markdown.

Output format:

{
  "score": 0,
  "missingSkills": "",
  "suggestions": ""
}

Job Description:
%s

Resume:
%s
""".formatted(jobDescription, resumeText);
        String response = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        System.out.println("RAW OLLAMA RESPONSE:");
        System.out.println(response);

        try {

            int start = response.indexOf("{");
            int end = response.lastIndexOf("}");

            if (start == -1 || end == -1) {
                throw new RuntimeException(
                        "No JSON found in AI response: " + response);
            }

            String json = response.substring(start, end + 1);

            System.out.println("EXTRACTED JSON:");
            System.out.println(json);

            return objectMapper.readValue(
                    json,
                    ScreeningResult.class
            );

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to parse AI response: " + response,
                    e
            );
        }
    }

    public String generateSummary(
            String resumeText) {

        String prompt = """
Generate a recruiter summary.

Include:

1. Strengths
2. Weaknesses
3. Hiring Recommendation

Resume:

%s
""".formatted(resumeText);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}