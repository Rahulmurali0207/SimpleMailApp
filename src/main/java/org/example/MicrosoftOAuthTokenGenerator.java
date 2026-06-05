package org.example;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class MicrosoftOAuthTokenGenerator {

    public static String generateAccessToken(
            String tenantId,
            String clientId,
            String clientSecret
    ) throws Exception {

        String tokenUrl =
                "https://login.microsoftonline.com/"
                        + tenantId
                        + "/oauth2/v2.0/token";

        String params =
                "client_id=" +
                        URLEncoder.encode(clientId, "UTF-8")

                        + "&client_secret=" +
                        URLEncoder.encode(clientSecret, "UTF-8")

                        + "&scope=" +
                        URLEncoder.encode(
                                "https://outlook.office.com/.default",
                                "UTF-8"
                        )

                        + "&grant_type=client_credentials";

        URL url = new URL(tokenUrl);

        HttpURLConnection connection =
                (HttpURLConnection) url.openConnection();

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

            String line;

            while ((line = errorReader.readLine()) != null) {

                errorResponse.append(line);
            }

            throw new RuntimeException(
                    "Microsoft OAuth Error : "
                            + errorResponse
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

        return jsonObject.getString("access_token");
    }
}
