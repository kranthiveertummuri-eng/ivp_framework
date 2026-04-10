package domain.web.featuresimpl.caseintake.SendEmail;

import data.SystemProperties;
import data.enums.InterfaceLanguage;
import data.dto.SendMailDto;
import utils.TestContext;

import java.util.Collections;
import java.util.stream.Collectors;

import static data.SystemProperties.*;

public class EmailUtil {

    public static void sendEmailWithAttachment(String subject, String emailAttachmentFileName) {

        final String emailAddressGlobal = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? SystemProperties.getValue("emailintake_toglobalemailaddress_ja") : SystemProperties.getValue("emailintake_toglobalemailaddress");
        final String emailAttachmentFilePath = EMAIL_ATTACHMENTS_FOLDER_PATH + emailAttachmentFileName;

        SendMailDto sendMailDto = SendMailDto.builder()
                .mailSubject(subject)
                .mailBody(subject)
//                .fileAttachmentPath(emailAttachmentFilePath + "|" + emailAttachmentFilePath + "|" + emailAttachmentFilePath + "|" + emailAttachmentFilePath)
                .fileAttachmentPath(emailAttachmentFilePath)
                .fileName(emailAttachmentFileName)
                .toEmailAddress(emailAddressGlobal)
                .build();

        System.out.println(sendMailDto.toString());
        new SendMailWithAttachment(sendMailDto)
                .sendMailWithAttachment();
        System.out.println("\nSend email:\n" + subject + "\n" + emailAttachmentFileName);
    }

    public static void sendEmailWithE2BAttachment(String subject, String emailAttachmentFileName) {

        final String emailAddressGlobal = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? SystemProperties.getValue("emailintake_toglobalemailaddress_ja") : SystemProperties.getValue("emailintake_toglobalemailaddress");
        final String emailAttachmentFilePath = RESOURCES_FOLDER_PATH + FILE_SEPERATOR + "/E2BAttachments/"+SystemProperties.environmentName+"/ModifiedE2BFiles/" + emailAttachmentFileName;

        SendMailDto sendMailDto = SendMailDto.builder()
                .mailSubject(subject)
                .mailBody(subject)
//                .fileAttachmentPath(emailAttachmentFilePath + "|" + emailAttachmentFilePath + "|" + emailAttachmentFilePath + "|" + emailAttachmentFilePath)
                .fileAttachmentPath(emailAttachmentFilePath)
                .fileName(emailAttachmentFileName)
                .toEmailAddress(emailAddressGlobal)
                .build();

        System.out.println(sendMailDto.toString());
        new SendMailWithAttachment(sendMailDto)
                .sendMailWithAttachment();
        System.out.println("\nSend email:\n" + subject + "\n" + emailAttachmentFileName);
    }

    public static void sendEmailAttachmentAttachedFewTimes(String subject, String emailAttachmentFileName, int attachmentCount) {
        final String emailAddressGlobal = SystemProperties.getValue("emailintake_toglobalemailaddress");
        final String emailAttachmentFilePath = RESOURCES_FOLDER_PATH + FILE_SEPERATOR + emailAttachmentFileName;
        final String emailAttachmentFilePathDuplicatedMultipleTimes = Collections
                .nCopies(attachmentCount, emailAttachmentFilePath)
                .stream().collect(Collectors.joining("|"));

        SendMailDto sendMailDto = SendMailDto.builder()
                .mailSubject(subject)
                .mailBody(subject)
                .fileAttachmentPath(emailAttachmentFilePathDuplicatedMultipleTimes)
                .fileName(emailAttachmentFileName)
                .toEmailAddress(emailAddressGlobal)
                .build();

        System.out.println(sendMailDto.toString());
        new SendMailWithAttachment(sendMailDto)
                .sendMailWithAttachment();
        System.out.println("\nSend email:\n" + subject + "\n" + emailAttachmentFileName);
    }
}
