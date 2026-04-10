package domain.web.featuresimpl.caseintake.SendEmail;

import data.SystemProperties;
import lombok.extern.java.Log;
import data.dto.SendMailDto;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import java.nio.file.FileSystems;
import java.util.Date;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.mail.search.FlagTerm;

import static data.SystemProperties.*;

@Log
public class SendMailWithAttachment {
    SendMailDto sendMailDto;

    public SendMailWithAttachment(SendMailDto sendMailDto) {
        this.sendMailDto = sendMailDto;
        System.err.println("Setting Mail Subject-->>" + sendMailDto.getMailSubject());
    }

    public static Properties propertiesSet(){
        Properties props = new Properties();
        props.put("mail.smtp.host", EMAILINTAKE_HOST);
        props.put("mail.smtp.socketFactory.port", "465");
        props.put("mail.smtp.socketFactory.class","javax.net.ssl.SSLSocketFactory");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.port", "465");
        return props;
    }

    public static Session iniSession(){
        Properties props= propertiesSet();
        Session session = Session.getInstance(props,
                new javax.mail.Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(EMAILINTAKE_FROMEMAILADDRESS, EMAILINTAKE_FROMEMAILADDRESSPASSWORD);
                    }
                });
        return session;
    }
    public void sendMailWithAttachment() {
        // get the session object
        Properties props = propertiesSet();


        // Get the Session object.
        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(EMAILINTAKE_FROMEMAILADDRESS, EMAILINTAKE_FROMEMAILADDRESSPASSWORD);
                    }
                });
        try {
            MimeMessage message = new MimeMessage(session);
            System.out.println("From: " + EMAILINTAKE_FROMEMAILADDRESS);
            message.setFrom(new InternetAddress(EMAILINTAKE_FROMEMAILADDRESS));
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(sendMailDto.getToEmailAddress()));
            message.setSubject(sendMailDto.getMailSubject());

            //3) create MimeBodyPart object and set your message text
            BodyPart messageBodyPart1 = new MimeBodyPart();
            messageBodyPart1.setText(sendMailDto.getMailBody());

            //4) create new MimeBodyPart object and set DataHandler object to this object
            MimeBodyPart messageBodyPart2 = new MimeBodyPart();

            String filename = sendMailDto.getFileAttachmentPath();
            String arr[] = filename.split("\\|");
            //multiple document can be read/attach by following ; symbol ex: ELEM-99437
            //5) create Multipart object and add MimeBodyPart objects to this object
            Multipart multipart = new MimeMultipart();
            for (String st : arr) {
                System.err.println("FILE PATH-->>" + FileSystems.getDefault().getPath(st).toString());
                DataSource source = new FileDataSource(FileSystems.getDefault().getPath(st).toString());
                messageBodyPart2.setDataHandler(new DataHandler(source));
                messageBodyPart2.setFileName(sendMailDto.getFileName());
                multipart.addBodyPart(messageBodyPart1);
                multipart.addBodyPart(messageBodyPart2);
            }

            //6) set the multiplart object to the message object
            message.setContent(multipart);

            //7) send message
            Transport.send(message);

            System.out.println("message sent....");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public Boolean checkInboxMailContent(String emailSubject, String emailBody) {
        // get the session object
        Properties props = propertiesSet();
        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(EMAILINTAKE_FROMEMAILADDRESS, EMAILINTAKE_FROMEMAILADDRESSPASSWORD);
                    }
                });
        try {
            Store store = session.getStore("imaps");
            store.connect(EMAILINTAKE_HOST, EMAILINTAKE_FROMEMAILADDRESS, EMAILINTAKE_FROMEMAILADDRESSPASSWORD);
            Folder inbox = store.getFolder("Inbox");
            inbox.open(Folder.READ_WRITE);

            // retrieve the messages from the folder in an array and print it
            Message[] messages = inbox.search(new FlagTerm(new Flags(Flags.Flag.SEEN), false));
            System.out.println("messages.length---" + messages.length);

            for (int i = messages.length-1; i >= (messages.length-20); i--) {
                Message message = messages[i];
                message.setFlag(Flags.Flag.SEEN, false);
                System.out.println(message.getSubject());
                if(message.getSubject().contains(emailSubject) && EmailContentReading.getTextFromMessage(message).contains(emailBody)) {
//                    sendMailDto(message.getSubject());
//                    sendMailDto(EmailContentReading.getTextFromMessage(message));
                    log.info("Subject: " + message.getSubject());
                    log.info("From: " + message.getFrom()[0]);
                    log.info("Text: " + EmailContentReading.getTextFromMessage(message));
                    return true;
                }
            }

        }catch(Exception e){
            log.info("Email content verification fail: "+ e.getMessage());
            return false;
        }
        return false;
    }

    public String fetchInboxMailContent(String emailSubject, String emailRegex, String From) {
        String verificationCode = "";
        // get the session object
        Properties props = propertiesSet();
        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(EMAILINTAKE_FROMEMAILADDRESS, EMAILINTAKE_FROMEMAILADDRESSPASSWORD);
                    }
                });
        //session = Session.getDefaultInstance(propertiesSet());
        try {
            Store store = session.getStore("imaps");
            store.connect(EMAILINTAKE_HOST, EMAILINTAKE_FROMEMAILADDRESS, EMAILINTAKE_FROMEMAILADDRESSPASSWORD);
            Folder inbox = store.getFolder("Inbox");
            inbox.open(Folder.READ_WRITE);

            // retrieve the messages from the folder in an array and print it
            Message[] messages = inbox.search(new FlagTerm(new Flags(Flags.Flag.SEEN), false));
            //System.out.println("messages.length---" + messages.length);

            for (int i = messages.length-1; i >= (messages.length-20); i--) {
                Message message = messages[i];
                message.setFlag(Flags.Flag.SEEN, false);
                //System.out.println(message.getSubject());
                if(message.getSubject().contains(emailSubject) && EmailContentReading.getTextFromMessage(message).contains("Verification Code:")) {
                    String emailContent = message.getContent().toString();
                    Pattern pattern = Pattern.compile("Verification Code:.+");
                    Matcher matcher = pattern.matcher(emailContent);
                    if (matcher.find()) {
                        emailContent = matcher.group();
                        emailContent.substring(1,emailContent.length()-1);
                        verificationCode = emailContent.replace("Verification Code:", "");
                        verificationCode=verificationCode.trim();
                    }

                    return verificationCode;
                }
            }

        }catch(Exception e){
            log.info("OTP Retrieval Failure : "+ e.getMessage());

        }
        return verificationCode;

    }


    public String getTimeStamp() {
        Date date = new Date();
        return date.getTime() + "";
    }
}
