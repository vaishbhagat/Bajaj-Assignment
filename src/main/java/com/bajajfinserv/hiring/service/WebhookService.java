package com.bajajfinserv.hiring.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;

@Service
public class WebhookService {

    @Autowired
    private RestTemplate restTemplate;
    
    @Autowired
    private SqlSolutionService sqlSolutionService;

    private static final String GENERATE_WEBHOOK_URL = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
    private static final String REG_NO = "REG12347";
    private static final String EMAIL = "john@example.com";
    private static final String NAME = "John Doe";

    public void executeWebhookProcess() {
        try {
            // Step 1: Generate webhook
            System.out.println("Step 1: Generating webhook...");
            WebhookResponse webhookResponse = generateWebhook();
            
            if (webhookResponse != null && webhookResponse.getWebhook() != null && webhookResponse.getAccessToken() != null) {
                System.out.println("Webhook generated successfully: " + webhookResponse.getWebhook());
                
                // Step 2: Solve SQL problem and get final query
                System.out.println("Step 2: Solving SQL problem...");
                String finalSqlQuery = sqlSolutionService.getSolutionQuery();
                System.out.println("Final SQL Query: " + finalSqlQuery);
                
                // Step 3: Submit solution
                System.out.println("Step 3: Submitting solution...");
                boolean submissionResult = submitSolution(webhookResponse.getWebhook(), 
                                                         webhookResponse.getAccessToken(), 
                                                         finalSqlQuery);
                
                if (submissionResult) {
                    System.out.println("Solution submitted successfully!");
                } else {
                    System.out.println("Failed to submit solution.");
                }
            } else {
                System.out.println("Failed to generate webhook.");
            }
        } catch (Exception e) {
            System.err.println("Error during webhook process: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private WebhookResponse generateWebhook() {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));

            WebhookRequest request = new WebhookRequest(NAME, REG_NO, EMAIL);
            
            HttpEntity<WebhookRequest> entity = new HttpEntity<>(request, headers);
            
            ResponseEntity<WebhookResponse> response = restTemplate.postForEntity(
                GENERATE_WEBHOOK_URL, entity, WebhookResponse.class);
            
            return response.getBody();
        } catch (Exception e) {
            System.err.println("Error generating webhook: " + e.getMessage());
            return null;
        }
    }

    private boolean submitSolution(String webhookUrl, String accessToken, String finalQuery) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", accessToken);

            SolutionRequest solutionRequest = new SolutionRequest(finalQuery);
            
            HttpEntity<SolutionRequest> entity = new HttpEntity<>(solutionRequest, headers);
            
            ResponseEntity<String> response = restTemplate.postForEntity(
                webhookUrl, entity, String.class);
            
            return response.getStatusCode().is2xxSuccessful();
        } catch (Exception e) {
            System.err.println("Error submitting solution: " + e.getMessage());
            return false;
        }
    }

    // Inner classes for request/response objects
    public static class WebhookRequest {
        private String name;
        private String regNo;
        private String email;

        public WebhookRequest(String name, String regNo, String email) {
            this.name = name;
            this.regNo = regNo;
            this.email = email;
        }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getRegNo() { return regNo; }
        public void setRegNo(String regNo) { this.regNo = regNo; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }

    public static class WebhookResponse {
        private String webhook;
        private String accessToken;

        public String getWebhook() { return webhook; }
        public void setWebhook(String webhook) { this.webhook = webhook; }
        public String getAccessToken() { return accessToken; }
        public void setAccessToken(String accessToken) { this.accessToken = accessToken; }
    }

    public static class SolutionRequest {
        private String finalQuery;

        public SolutionRequest(String finalQuery) {
            this.finalQuery = finalQuery;
        }

        public String getFinalQuery() { return finalQuery; }
        public void setFinalQuery(String finalQuery) { this.finalQuery = finalQuery; }
    }
}