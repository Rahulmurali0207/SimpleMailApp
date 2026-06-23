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
               "1//042OgAspBCQJWCgYIARAAGAQSNwF-L9Ir7cmMuYSxuegJR1ptTe1qx0Yp1dYs7SBLeSaAw1yI-9Cdp-gMx2pHWv75u-AMWRm7gjo";
        try {

            Properties props = new Properties();

            props.put(
                    "mail.store.protocol",
                    "pop3s"
            );

            props.put(
                    "mail.pop3s.ssl.enable",
                    "true"
            );

            props.put(
                    "mail.pop3s.auth",
                    "true"
            );

//            props.put(
//                    "mail.pop3s.sasl.enable",
//                    "true"
//            );

            props.put(
                    "mail.pop3s.sasl.mechanisms",
                    "XOAUTH2"
            );

//            props.put(
//                    "mail.pop3s.auth.mechanisms",
//                    "XOAUTH2"
//            );

            props.put(
                    "mail.pop3s.auth.login.disable",
                    "true"
            );

            props.put(
                    "mail.pop3s.auth.plain.disable",
                    "true");
            props.put("mail.debug", "true");
            props.put("mail.debug.auth", "true");

            props.put("mail.pop3s.auth.mechanisms", "XOAUTH2");
//            props.put("mail.pop3s.auth.xoauth2.disable", "false");
//            props.put("mail.pop3s.sasl.enable", "true");
//            props.put("mail.pop3s.sasl.mechanisms", "XOAUTH2");
            props.put("mail.store.protocol", "pop3s");
            props.put("mail.pop3s.ssl.enable", "true");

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
                    session.getStore("pop3s");

            System.out.println(
                    "Connecting to Gmail POP3..."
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
                    "pop.gmail.com",
                    995,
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