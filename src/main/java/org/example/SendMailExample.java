package org.example;

import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import java.util.Properties;

public class SendMailExample {

    public static void main(String[] args) {

        final String fromEmail =
                "rahuljenis2015@gmail.com";

        final String toEmail =
                "rahuljenis2015@gmail.com";

        // OAuth
        final String clientId =
                "1084067209143-u1j8pr30hndv5kvsg4s9vll7ttmj7vqg.apps.googleusercontent.com";

        final String clientSecret =
                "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";

        final String refreshToken =
                "1//040f9zg_cu7_jCgYIARAAGAQSNwF-L9IrDrdz376vpbE_GlN8PXHmIaSwxK3xOErH4qxGGvMnvufaQCUyqA6rDi5RWA6AOobd0pU";

        try {

            Properties props = new Properties();

            props.put("mail.smtp.host", "smtp.gmail.com");

            props.put("mail.smtp.port", "587");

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

            Session session =
                    Session.getDefaultInstance(
                            props,
                            new GoogleOAuth2Authenticator(
                                    fromEmail,
                                    clientId,
                                    clientSecret,
                                    refreshToken
                            )
                    );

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
                    "OAuth2 Authenticator Test"
            );

            message.setText(
                    "Mail sent using OAuth2 Authenticator"
            );

            //No manual
            Transport.send(message);

            System.out.println(
                    "Email Sent Successfully!"
            );

        } catch (Exception e) {

            System.out.println(
                    "Error while sending email"
            );

            e.printStackTrace();
        }
    }
}