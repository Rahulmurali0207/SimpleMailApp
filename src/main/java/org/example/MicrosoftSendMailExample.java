
package org.example;

import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import java.util.Properties;

public class MicrosoftSendMailExample {

    public static void main(String[] args) {

        final String fromEmail =
                "testmail@hexagram.in";

        final String toEmail =
                "rahuljenis2015@gmail.com";

        // MicrosoftOAuth

        final String tenantId =
                "710e5d41-3bae-4729-9181-aa7148cc60ba" ;

        final String clientId =
                "35a22e17-b88c-4574-b32f-484b941614fa";

        final String clientSecret =
                "Ygy8Q~.TBjs6ZNvjH6IorrxHpAgacXjV3hHAxbFY";

        try {

            // Authenticator

            MicrosoftOAuth2Authenticator authenticator =
                    new MicrosoftOAuth2Authenticator(
                            fromEmail,
                            tenantId,
                            clientId,
                            clientSecret
                    );

            // SMTP Properties

            Properties props = new Properties();

            props.put(
                    "mail.smtp.host",
                    "smtp.office365.com"
            );

            props.put(
                    "mail.smtp.port",
                    "587"
            );

            props.put(
                    "mail.smtp.starttls.enable",
                    "true"
            );

            props.put(
                    "mail.smtp.auth",
                    "true"
            );

            props.put(
                    "mail.smtp.auth.mechanisms",
                    "XOAUTH2"
            );

            props.put(
                    "mail.smtp.auth.login.disable",
                    "true"
            );

            props.put(
                    "mail.smtp.auth.plain.disable",
                    "true"
            );

            props.put(
                    "mail.smtp.ssl.protocols",
                    "TLSv1.2"
            );

            // Session

            Session session =
                    Session.getInstance(
                            props,
                            authenticator
                    );

            // Mail Message

            MimeMessage message =
                    new MimeMessage(session);

            message.setFrom(
                    new InternetAddress(fromEmail)
            );

            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(toEmail)
            );

            message.setSubject(
                    "Microsoft OAuth2 Mail Test"
            );

            message.setText(
                    "Mail sent using Microsoft OAuth2"
            );

            // Send Mail

            Transport.send(message);

            System.out.println(
                    "Microsoft Email Sent Successfully!"
            );

        } catch (Exception e) {

            System.out.println(
                    "Error while sending Microsoft email"
            );

            e.printStackTrace();
        }
    }
}

