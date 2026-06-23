package org.example;

import javax.mail.*;

import java.util.Properties;

public class MicrosoftReadMailExample {

    public static void main(String[] args) {

        final String email =
                "testmail@hexagram.in";

//        final String tenantId =
//                "710e5d41-3bae-4729-9181-aa7148cc60ba";
//
//        final String clientId =
//                "35a22e17-b88c-4574-b32f-484b941614fa";
//
//        final String clientSecret =
//                "Ygy8Q~.TBjs6ZNvjH6IorrxHpAgacXjV3hHAxbFY";

        try {

            // Authenticator

//            MicrosoftOAuth2Authenticator authenticator =
//                    new MicrosoftOAuth2Authenticator(
//                            email,
//                            tenantId,
//                            clientId,
//                            clientSecret
//                    );

            // IMAP Properties

            Properties props = new Properties();

            props.put("mail.store.protocol", "pop3s");
//            props.put("mail.imaps.host", "outlook.office365.com");
//            props.put("mail.imaps.port", "993");
//            props.put("mail.imaps.ssl.enable", "true");
            props.put("mail.debug", "true");
            props.put("mail.debug.auth", "true");
//            props.put("mail.imaps.auth.mechanisms", "XOAUTH2");

            props.put("mail.pop3s.ssl.enable", "true");
            props.put("mail.pop3s.auth", "true");
//            props.put("mail.pop3s.auth.mechanisms", "XOAUTH2");
//            props.put("mail.pop3s.sasl.enable", "true");
////            props.put("mail.pop3s.sasl.mechanisms", "XOAUTH2");
//            props.put("mail.pop3s.auth.login.disable", "true");
//            props.put("mail.pop3s.auth.plain.disable", "true");
//            props.put("mail.pop3s.auth.xoauth2.disable", "false");


            // Session

            Session session =
                    Session.getInstance(props);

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
                    session.getStore("pop3s");

            //Connect

            String password = "hexgen@2";

            store.connect(
                    "outlook.office365.com",
                    email,
                    password
            );
            //Inbox
            Folder inbox = store.getFolder("INBOX");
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

