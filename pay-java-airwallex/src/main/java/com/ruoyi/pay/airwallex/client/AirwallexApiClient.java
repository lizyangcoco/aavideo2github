package com.ruoyi.pay.airwallex.client;

import com.ruoyi.pay.airwallex.client.exception.AirwallexApiException;
import com.ruoyi.pay.airwallex.model.AuthenticationRequest;
import com.ruoyi.pay.airwallex.model.AuthenticationResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

@Slf4j
@Component
public class AirwallexApiClient {

    private static final String SANDBOX_API_BASE_URL = "https://api-demo.airwallex.com/api/v1";
    private static final String PRODUCTION_API_BASE_URL = "https://api.airwallex.com/api/v1";
    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");

    private final OkHttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final String clientId;
    private final String apiKey;
    private final String apiBaseUrl;

    private String accessToken;
    private long tokenExpiryTimeMillis;

    public AirwallexApiClient(
            @Value("${airwallex.clientId}") String clientId,
            @Value("${airwallex.apiKey}") String apiKey,
            @Value("${airwallex.isSandbox}") boolean isSandbox) {
        this.clientId = clientId;
        this.apiKey = apiKey;
        this.apiBaseUrl = isSandbox ? SANDBOX_API_BASE_URL : PRODUCTION_API_BASE_URL;
        this.objectMapper = new ObjectMapper();
        this.httpClient = new OkHttpClient.Builder()
                .connectTimeout(10, TimeUnit.SECONDS)
                .writeTimeout(10, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .build();
    }

    /**
     * Authenticates with Airwallex API and obtains an access token.
     * If the current token is expired or not present, a new one will be fetched.
     * @return Access token string.
     * @throws AirwallexApiException if authentication fails.
     */
    public String getAccessToken() {
        if (accessToken == null || System.currentTimeMillis() >= tokenExpiryTimeMillis) {
            log.info("Access token is expired or not present. Fetching a new one.");
            authenticate();
        }
        return accessToken;
    }

    private synchronized void authenticate() {
        if (accessToken != null && System.currentTimeMillis() < tokenExpiryTimeMillis) {
            // Another thread already authenticated
            return;
        }

        String authUrl = apiBaseUrl + "/authentication/login";
        AuthenticationRequest authRequest = AuthenticationRequest.builder()
                .client_id(clientId)
                .api_key(apiKey)
                .build();

        try {
            String requestBody = objectMapper.writeValueAsString(authRequest);
            Request request = new Request.Builder()
                    .url(authUrl)
                    .post(RequestBody.create(JSON, requestBody))
                    .header("Content-Type", "application/json")
                    .header("x-client-id",authRequest.getClient_id())
                    .header("x-api-key",authRequest.getApi_key())
                    .build();

            try (Response response = httpClient.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    String errorBody = Objects.requireNonNull(response.body()).string();
                    log.error("Authentication failed: {} - {}", response.code(), errorBody);
                    throw new AirwallexApiException(response.code(), "AUTH_FAILED", errorBody, "Failed to authenticate with Airwallex.");
                }

                AuthenticationResponse authResponse = objectMapper.readValue(Objects.requireNonNull(response.body()).string(), AuthenticationResponse.class);
                this.accessToken = authResponse.getToken();
                // Set expiry time a bit before actual expiry to avoid using an expired token
                this.tokenExpiryTimeMillis = System.currentTimeMillis() + (60 * 1000); // 1 minute buffer
                log.info("Successfully authenticated. Token expires in {} seconds.", authResponse.getExpires_in());
            }
        } catch (IOException e) {
            log.error("Network or JSON processing error during authentication", e);
            throw new AirwallexApiException("Network or JSON processing error during authentication", e);
        }
    }

    /**
     * Makes a POST request to the Airwallex API.
     * @param path The API endpoint path (e.g., "/pa/payments/create").
     * @param requestBodyObject The request body object to be serialized to JSON.
     * @param responseType The class type of the expected response.
     * @param <T> Type of the response object.
     * @return The deserialized response object.
     * @throws AirwallexApiException if the API call fails.
     */
    public <T> T post(String path, Object requestBodyObject, Class<T> responseType) {
        String url = apiBaseUrl + path;
        String token = getAccessToken(); // Ensures token is fresh

        try {
            String requestBody = objectMapper.writeValueAsString(requestBodyObject);
            Request request = new Request.Builder()
                    .url(url)
                    .post(RequestBody.create(JSON, requestBody))
                    .header("Authorization", "Bearer " + token)
                    .header("Content-Type", "application/json")
//                    .header("x-api-version", "2025-09-30") // Use the latest API version found in docs
                    .build();

            try (Response response = httpClient.newCall(request).execute()) {
                String responseBody = Objects.requireNonNull(response.body()).string();
                if (!response.isSuccessful()) {
                    log.error("API POST request failed: {} - {}", response.code(), responseBody);
                    // Attempt to parse error response if available
                    // ErrorResponse error = objectMapper.readValue(responseBody, ErrorResponse.class);
                    throw new AirwallexApiException(response.code(), "API_ERROR", responseBody, "Airwallex API POST request failed.");
                }
                return objectMapper.readValue(responseBody, responseType);
            }
        } catch (IOException e) {
            log.error("Network or JSON processing error during POST request to {}", path, e);
            throw new AirwallexApiException("Network or JSON processing error during POST request", e);
        }
    }

    /**
     * Makes a GET request to the Airwallex API.
     * @param path The API endpoint path (e.g., "/pa/payments/{id}").
     * @param responseType The class type of the expected response.
     * @param <T> Type of the response object.
     * @return The deserialized response object.
     * @throws AirwallexApiException if the API call fails.
     */
    public <T> T get(String path, Class<T> responseType) {
        String url = apiBaseUrl + path;
        String token = getAccessToken(); // Ensures token is fresh

        try {
            Request request = new Request.Builder()
                    .url(url)
                    .get()
                    .header("Authorization", "Bearer " + token)
                    .header("Content-Type", "application/json")
                    .header("x-api-version", "2025-09-30") // Use the latest API version found in docs
                    .build();

            try (Response response = httpClient.newCall(request).execute()) {
                String responseBody = Objects.requireNonNull(response.body()).string();
                if (!response.isSuccessful()) {
                    log.error("API GET request failed: {} - {}", response.code(), responseBody);
                    throw new AirwallexApiException(response.code(), "API_ERROR", responseBody, "Airwallex API GET request failed.");
                }
                return objectMapper.readValue(responseBody, responseType);
            }
        } catch (IOException e) {
            log.error("Network or JSON processing error during GET request to {}", path, e);
            throw new AirwallexApiException("Network or JSON processing error during GET request", e);
        }
    }
}

