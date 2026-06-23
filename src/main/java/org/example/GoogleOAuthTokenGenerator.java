package org.example;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class GoogleOAuthTokenGenerator {

    private static final String TOKEN_URL =
            "https://oauth2.googleapis.com/token";

    // Cached
    private static String cachedAccessToken;

    // TIMEX
    private static long tokenExpiryTime;

    public static synchronized String generateAccessToken(
            String clientId,
            String clientSecret,
            String refreshToken
    ) throws Exception {

        // Reusetokenifstill valid
        if (cachedAccessToken != null &&
                System.currentTimeMillis() < tokenExpiryTime) {

            System.out.println(
                    "Using Cached Access Token"
            );

            return cachedAccessToken;
        }

        System.out.println(
                "Generating NEW Access Token"
        );

        String params =
                "client_id=" +
                        URLEncoder.encode(clientId, "UTF-8") +

                        "&client_secret=" +
                        URLEncoder.encode(clientSecret, "UTF-8") +

                        "&refresh_token=" +
                        URLEncoder.encode(refreshToken, "UTF-8") +

                        "&grant_type=refresh_token";

        URL url = new URL(TOKEN_URL);

        HttpURLConnection connection =
                (HttpURLConnection)
                        url.openConnection();

        connection.setRequestMethod("POST");

        connection.setDoOutput(true);

        connection.setRequestProperty(
                "Content-Type",
                "application/x-www-form-urlencoded"
        );

        OutputStream os =
                connection.getOutputStream();

        os.write(params.getBytes());

        os.flush();

        os.close();

        int responseCode =
                connection.getResponseCode();

        if (responseCode != 200) {

            BufferedReader errorReader =
                    new BufferedReader(
                            new InputStreamReader(
                                    connection.getErrorStream()
                            )
                    );

            StringBuilder errorResponse =
                    new StringBuilder();

            String errorLine;

            while ((errorLine = errorReader.readLine()) != null) {

                errorResponse.append(errorLine);
            }

            errorReader.close();

            System.out.println(
                    "GOOGLE ERROR RESPONSE = "
                            + errorResponse.toString()
            );

            throw new RuntimeException(
                    "Failed to generate access token. HTTP Code : "
                            + responseCode
            );
        }

        BufferedReader reader =
                new BufferedReader(
                        new InputStreamReader(
                                connection.getInputStream()
                        )
                );

        StringBuilder response =
                new StringBuilder();

        String line;

        while ((line = reader.readLine()) != null) {

            response.append(line);
        }

        reader.close();

        JSONObject jsonObject =
                new JSONObject(response.toString());
        System.out.println(
                "FULL TOKEN RESPONSE = "
                        + response.toString()
        );

        // Cache Token
        cachedAccessToken =
                jsonObject.getString("access_token");

        int expiresIn =
                jsonObject.getInt("expires_in");

        // Expiry Time Calculation
        tokenExpiryTime =
                System.currentTimeMillis() +
                        ((expiresIn - 60) * 1000L);

        System.out.println(
                "Token Valid Till : " +
                        tokenExpiryTime
        );

        return cachedAccessToken;
    }
}