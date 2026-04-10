package web.caseintake.intakeitems.ELEM_87650;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import helpers.DateHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static org.testng.Assert.assertNotEquals;
import static utils.FileUtil.getFileType;

public class VerifyInboxDateAttachedRedactedTest extends CIBaseWebTest {

    private InboxComponentModel inbox;
    private LocalDate createdDate;
    private String dateAttached;
    private LocalDateTime dateAddedBack = LocalDateTime.now().plusDays(10);


    @TmsLinks({@TmsLink("ELEM-89464")})
    @Description("CI -> Intake has document uploaded in the past -> Send the document for processing/redaction-> " +
            "CreatedDate for the document created by the System has the current date -> Create Intake-> " +
            "Date Attached equals CreatedDate for all documents")
    @Test
    public void verifyInboxDateAttachedRedactedTest() {
        inbox = SOQLHelpers.getInboxWithDocumentInPast();
        initDateTimeOfDocument(inbox.getFileName());
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, getOriginSdModel()))
                .add(new RedactFileInboxFeature(inbox, getSdModel()))
                .add(new VerifyInboxCreatedDateFeature(inbox, getOriginSdModel()))
                .trigger();

        initDateTimeOfDocument(getRedactedModel().getFileName());
        add(new VerifyInboxCreatedDateFeature(inbox, getRedactedModel()))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP1, getOriginSdModel().getFileName()))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP1, getRedactedModel().getFileName()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new VerifyIntakeCreatedDateFeature(inbox, getRedactedModel()))
                .triggerWithoutLogin();

        initDateTimeOfDocument(getOriginSdModel().getFileName());
        add(new VerifyIntakeCreatedDateFeature(inbox, getOriginSdModel()))
                .triggerWithoutLogin();
    }

    private SDDto getSdModel() {
        return SDDto.builder()
                .fileName(inbox.getFileName())
                .storageFileType(getFileType(inbox.getFileName()))
                .build();
    }

    private SDDto getOriginSdModel() {
        return SDDto.builder()
                .fileName(inbox.getFileName())
                .createdDate(createdDate.toString())
                .dateAttached(dateAttached)
                .build();
    }

    private SDDto getRedactedModel() {
        return SDDto.builder()
                .fileName(StringUtils.substringBeforeLast(getSdModel().getFileName(), ".") + "_redacted.pdf")
                .createdDate(createdDate.toString())
                .dateAttached(dateAttached)
                .build();
    }

    private void initDateTimeOfDocument(String fileName) {
        LocalDateTime currentDate = LocalDateTime.parse(SOQLHelpers.getDateAddedByInboxIdDocumentName(inbox.getId(), fileName), DateHelper.dateTimeFormat000);
        assertNotEquals(dateAddedBack, currentDate, "Date attached value is not updated");
        dateAddedBack = currentDate;
        Instant instant = dateAddedBack.atZone(ZoneId.of("GMT")).toInstant();
        createdDate = LocalDate.ofInstant(instant, ZoneId.of("America/Panama"));
        dateAttached = LocalDateTime.ofInstant(instant, ZoneId.of("America/Panama")).format(DateTimeFormatter.ofPattern("dd-MMM-yyyy hh:mm a"));
    }
}
