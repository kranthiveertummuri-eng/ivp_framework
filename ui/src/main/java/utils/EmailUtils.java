package utils;

import data.enums.caseintake.StorageFileName;
import helpers.EnvironmentHelper;
import lombok.extern.java.Log;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import java.io.File;
import java.io.IOException;
import java.util.Properties;

@Log
public class EmailUtils {

    private static final String TO_EMAIL = EnvironmentHelper.ENV.getGlobalBUEmail();
    private static final String USERNAME = "svtiqvia@gmail.com";
    private static final String PASSWORD = "zuadtsqpkkvyvsuy";


    public void sendEmailWithSubject(String subject, StorageFileName... storageFileName) {
        sendEmailWithSubject(TO_EMAIL, subject, storageFileName);
    }

    public void sendEmailWithSubject(String email, String subject, StorageFileName... storageFileName) {
        Session session = connectToEmail();
        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(USERNAME));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(email));
            message.setSubject(subject);

            Multipart multipart = new MimeMultipart();

            for (int i = 0; i < storageFileName.length; i++) {
                MimeBodyPart attachmentPart = new MimeBodyPart();
                attachmentPart.attachFile(FileUtil.getFileFromEmailAttachmentsByName(storageFileName[i]));
                multipart.addBodyPart(attachmentPart);
            }

            message.setContent(multipart);
            log.info(String.format("Sending email to %s ...", TO_EMAIL));
            Transport.send(message);
            log.info("Email was sent successfully!");
        } catch (MessagingException | IOException e) {
            e.printStackTrace();
        }
    }
    public void sendEmailWithSubject(String toEmail, String subject, File... fileName) {
        Session session = connectToEmail();
        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(USERNAME));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject(subject);

            Multipart multipart = new MimeMultipart();

            for (int i = 0; i < fileName.length; i++) {
                MimeBodyPart attachmentPart = new MimeBodyPart();
                attachmentPart.attachFile(FileUtil.getFileByName(fileName[i].getName()).exists() ? FileUtil.getFileByName(fileName[i].getName()) : FileUtil.getFileFromEmailAttachmentsByName(fileName[i].getName()));
                multipart.addBodyPart(attachmentPart);
            }

            message.setContent(multipart);
            log.info(String.format("Sending email to %s ...", toEmail));
            Transport.send(message);
            log.info("Email was sent successfully!");
        } catch (MessagingException | IOException e) {
            e.printStackTrace();
        }
    }

    private static Session connectToEmail() {
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.socketFactory.port", "465");
        props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.port", "465");

        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(USERNAME, PASSWORD);
                    }
                });
        return session;
    }
}
