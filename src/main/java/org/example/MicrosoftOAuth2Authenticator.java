package org.example;

import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;

public class MicrosoftOAuth2Authenticator
        extends Authenticator {

    private final String email;

    private final String tenantId;

    private final String clientId;

    private final String clientSecret;

    public MicrosoftOAuth2Authenticator(
            String email,
            String tenantId,
            String clientId,
            String clientSecret
    ) {

        this.email = email;

        this.tenantId = tenantId;

        this.clientId = clientId;

        this.clientSecret = clientSecret;
    }

    @Override
    protected PasswordAuthentication
    getPasswordAuthentication() {

        try {

            System.out.println(
                    "Generating Microsoft Access Token..."
            );

            String accessToken =
                    MicrosoftOAuthTokenGenerator
                            .generateAccessToken(
                                    tenantId,
                                    clientId,
                                    clientSecret
                            );

            System.out.println(
                    "Microsoft Access Token Generated"
            );

            return new PasswordAuthentication(
                    email,
                    accessToken
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Error generating Microsoft token",
                    e
            );
        }
    }
}
