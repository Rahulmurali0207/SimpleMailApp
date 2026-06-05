package org.example;

import javax.mail.*;
import java.util.Properties;

public class ReadMailExample {

    public static void main(String[] args) {

        final String email =
                "rahuljenis2015@gmail.com";

        final String clientId =
                 "1084067209143-u1j8pr30hndv5kvsg4s9vll7ttmj7vqg.apps.googleusercontent.com";

        final String clientSecret =
                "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";

        final String refreshToken =
               "1//04xAwZNwNv7X4CgYIARAAGAQSNwF-L9Ir6ywX8FfoT99I40jlPXnGCuOTdqkOkHWZY74_slfer8-Pwc3I7Fcu67Mb_Ln5L7n_KOU";
        try {

            Properties props = new Properties();

            props.put(
                    "mail.store.protocol",
                    "imaps"
            );

            props.put(
                    "mail.imap.ssl.enable",
                    "true"
            );

            props.put(
                    "mail.imap.auth",
                    "true"
            );

            props.put(
                    "mail.imap.auth.mechanisms",
                    "XOAUTH2"
            );

            props.put(
                    "mail.imap.auth.login.disable",
                    "true"
            );

            props.put(
                    "mail.imap.auth.plain.disable",
                    "true"
            );
            props.put("mail.imap.sasl.enable", "true");

            props.put(
                    "mail.imap.sasl.mechanisms",
                    "XOAUTH2"
            );

            props.put(
                    "mail.imap.auth.ntlm.disable",
                    "true"
            );

            props.put(
                    "mail.imap.auth.xoauth2.disable",
                    "false"
            );

            props.put(
                    "mail.imap.auth.mechanisms",
                    "XOAUTH2"
            );

            props.put(
                    "mail.imap.sasl.enable",
                    "true"
            );

            props.put(
                    "mail.imap.sasl.mechanisms",
                    "XOAUTH2"
            );

            props.put(
                    "mail.imap.auth.login.disable",
                    "true"
            );

            props.put(
                    "mail.imap.auth.plain.disable",
                    "true"
            );

            props.put(
                    "mail.imap.auth.ntlm.disable",
                    "true"
            );
            props.put(
                    "mail.imap.auth.mechanisms",
                    "XOAUTH2"
            );

            props.put(
                    "mail.imap.auth.xoauth2.disable",
                    "false"
            );
            props.put("mail.imaps.auth.mechanisms", "XOAUTH2");
            props.put("mail.imaps.sasl.enable", "true");
            props.put("mail.imaps.sasl.mechanisms", "XOAUTH2");


            String accessToken =
                    GoogleOAuthTokenGenerator
                            .generateAccessToken(
                                    clientId,
                                    clientSecret,
                                    refreshToken
                            );
            Session session =
                    Session.getInstance(props);

            session.setDebug(true);

            Store store =
                    session.getStore("imaps");

            System.out.println(
                    "Connecting to Gmail IMAP..."
            );

            System.out.println(
                    "TOKEN = " +
                            GoogleOAuthTokenGenerator
                                    .generateAccessToken(
                                            clientId,
                                            clientSecret,
                                            refreshToken
                                    )
            );

            store.connect(
                    "imap.gmail.com",
                    993,
                    email,
                    accessToken
            );

            System.out.println(
                    "Connected Successfully"
            );

            Folder inbox =
                    store.getFolder("INBOX");

            inbox.open(
                    Folder.READ_ONLY
            );

            Message[] messages =
                    inbox.getMessages();

            System.out.println(
                    "Total Messages: "
                            + messages.length
            );

            int start =
                    Math.max(
                            0,
                            messages.length - 5
                    );

            for (int i = start;
                 i < messages.length;
                 i++) {

                Message message =
                        messages[i];

                System.out.println(
                        "---------------------------------"
                );

                System.out.println(
                        "Subject: "
                                + message.getSubject()
                );

                System.out.println(
                        "From: "
                                + message.getFrom()[0]
                );

                System.out.println(
                        "Sent Date: "
                                + message.getSentDate()
                );
            }

            inbox.close(false);

            store.close();

            System.out.println(
                    "IMAP Connection Closed"
            );

        } catch (Exception e) {

            System.out.println(
                    "Error while reading mail"
            );

            e.printStackTrace();
        }
    }
}