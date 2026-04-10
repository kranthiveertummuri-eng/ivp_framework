package domain.web.featuresimpl.caseintake.SendEmail;


import data.SystemProperties;

import javax.mail.*;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Date;
import java.util.Properties;

import static javax.mail.Transport.send;

public class SendMailWithoutAttachment {

    public void sendMailWithoutAttachment(String emailAddress, String mailBodyToBeUsed) {
        // Get the session object
        Properties props = new Properties();
        props.put("mail.smtp.host", SystemProperties.EMAILINTAKE_HOST);
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(SystemProperties.EMAILINTAKE_FROMEMAILADDRESS, SystemProperties.EMAILINTAKE_FROMEMAILADDRESSPASSWORD);
            }
        });

        // Compose the message
        try {

            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(SystemProperties.EMAILINTAKE_FROMEMAILADDRESS));
            message.addRecipient(Message.RecipientType.TO,
                    new InternetAddress(emailAddress));
            message.setSubject("Adverse Event" + getTimeStamp());
            message.setText(mailBodyToBeUsed);

            // send the message
            send(message);

        } catch (AddressException e) {
            e.printStackTrace();
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }

    public String getTimeStamp() {
        Date date = new Date();
        return date.getTime() + "";
    }
}
