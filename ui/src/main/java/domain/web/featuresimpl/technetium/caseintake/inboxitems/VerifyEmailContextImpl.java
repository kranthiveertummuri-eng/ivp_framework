package domain.web.featuresimpl.technetium.caseintake.inboxitems;

import data.dto.EmailDto;
import data.dto.SendMailDto;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.SendEmail.EmailContentReading;
import domain.web.featuresimpl.caseintake.SendEmail.SendMailWithAttachment;
import org.testng.Assert;
import lombok.extern.java.Log;
import reporting.CustomOperations.DataInsert_ExtentReport;

import javax.mail.*;
import javax.mail.search.FlagTerm;
import java.util.Properties;

import static data.SystemProperties.*;

@Log
public class VerifyEmailContextImpl implements Feature {
    String emailSub, emailBody;
    boolean flag;
    public VerifyEmailContextImpl(String emailSub, String emailBody, boolean flag){

        this.emailSub=emailSub;
        this.emailBody=emailBody;
        this.flag=flag;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        checkInboxMailContent(emailSub, emailBody);
    }

    public void checkInboxMailContent(String emailSubject, String emailBody) {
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


            for (int i = messages.length-1; i >= (messages.length-20); i--) {
                Message message = messages[i];
                message.setFlag(Flags.Flag.SEEN, false);
                if(message.getSubject().contains(emailSubject) && EmailContentReading.getTextFromMessage(message).contains(emailBody)) {
                    log.info("Subject: " + message.getSubject());
                    log.info("From: " + message.getFrom()[0]);
                    log.info("Text: " + EmailContentReading.getTextFromMessage(message));
                    flag = true;
                    DataInsert_ExtentReport.dataInsertion("Verify Email Subject  : ", message.getSubject());
                    DataInsert_ExtentReport.dataInsertion("Verify Email Content  : ", EmailContentReading.getTextFromMessage(message));
                }
            }
        }catch(Exception e){
            log.info("Email content verification fail: "+ e.getMessage());
        }
        Assert.assertTrue(flag);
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
}
