package org.example;

import javax.mail.*;

import java.util.Properties;

public class MicrosoftReadMailExample {

    public static void main(String[] args) {

        final String email =
                "testmail@hexagram.in";

        final String tenantId =
                "710e5d41-3bae-4729-9181-aa7148cc60ba";

        final String clientId =
                "35a22e17-b88c-4574-b32f-484b941614fa";

        final String clientSecret =
                "Ygy8Q~.TBjs6ZNvjH6IorrxHpAgacXjV3hHAxbFY";

        try {

            // Authenticator

            MicrosoftOAuth2Authenticator authenticator =
                    new MicrosoftOAuth2Authenticator(
                            email,
                            tenantId,
                            clientId,
                            clientSecret
                    );

            // IMAP Properties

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

            props.put(
                    "mail.imap.sasl.enable",
                    "true"
            );

            props.put(
                    "mail.imap.sasl.mechanisms",
                    "XOAUTH2"
            );

            props.put(
                    "mail.debug",
                    "true"
            );

            props.put(
                    "mail.debug.auth",
                    "true"
            );

            props.put(
                    "mail.imap.auth.ntlm.disable",
                    "true"
            );

            props.put(
                    "mail.imap.auth.xoauth2.disable",
                    "false"
            );


            // Session

            Session session =
                    Session.getInstance(
                            props,
                            new MicrosoftOAuth2Authenticator(
                                    email,
                                    tenantId,
                                    clientId,
                                    clientSecret
                            )
                    );

            session.setDebug(true);

            //Store

            System.out.println(
                    "mail.imap.auth="
                            + props.getProperty(
                            "mail.imap.auth"
                    )
            );

            System.out.println(
                    "mail.imap.auth.mechanisms="
                            + props.getProperty(
                            "mail.imap.auth.mechanisms"
                    )
            );

            System.out.println(
                    "mail.imap.sasl.enable="
                            + props.getProperty(
                            "mail.imap.sasl.enable"
                    )
            );

            System.out.println(
                    "mail.imap.sasl.mechanisms="
                            + props.getProperty(
                            "mail.imap.sasl.mechanisms"
                    )
            );


            Store store =
                    session.getStore("imaps");

            //Connect

            store.connect(
                    "outlook.office365.com",
                    email,
                    null
            );

            //Inbox

            Folder inbox =
                    store.getFolder("INBOX");

            inbox.open(Folder.READ_ONLY);

            //Messages

            Message[] messages =
                    inbox.getMessages();

            System.out.println(
                    "Total Messages : "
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
                        "--------------------------"
                );

                System.out.println(
                        "Subject : "
                                + message.getSubject()
                );

                System.out.println(
                        "From : "
                                + message.getFrom()[0]
                );

                System.out.println(
                        "Sent Date : "
                                + message.getSentDate()
                );
            }

            inbox.close(false);

            store.close();

        } catch (Exception e) {

            System.out.println(
                    "Error while reading Microsoft mail"
            );

            e.printStackTrace();
        }
    }
}

