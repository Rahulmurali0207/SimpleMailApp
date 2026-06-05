package org.example;

import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;

public class GoogleOAuth2Authenticator
        extends Authenticator {

    private final String username;

    private final String clientId;

    private final String clientSecret;

    private final String refreshToken;

    public GoogleOAuth2Authenticator(
            String username,
            String clientId,
            String clientSecret,
            String refreshToken
    ) {

        this.username = username;

        this.clientId = clientId;

        this.clientSecret = clientSecret;

        this.refreshToken = refreshToken;
    }

    @Override
    protected PasswordAuthentication
    getPasswordAuthentication() {

        try {

            System.out.println(
                    "Generating OAuth2 Access Token..."
            );

            String accessToken =
                    GoogleOAuthTokenGenerator
                            .generateAccessToken(
                                    clientId,
                                    clientSecret,
                                    refreshToken
                            );

            System.out.println(
                    "Access Token Generated Successfully"
            );

            return new PasswordAuthentication(
                    username,
                    accessToken
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Error while generating access token",
                    e
            );
        }
    }
}
