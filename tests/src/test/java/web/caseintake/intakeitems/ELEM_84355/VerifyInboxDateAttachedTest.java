package web.caseintake.intakeitems.ELEM_84355;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import helpers.DateHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class VerifyInboxDateAttachedTest extends CIBaseWebTest {

    InboxComponentModel inboxItemModel;
    LocalDate createdDate;
    String dateAttached;


    @TmsLinks({@TmsLink("ELEM-86340")})
    @Description("CI -> Inbox with any document uploaded in past -> Create Intake item with existing document -> " +
            "Compare Created Date from Inbox SD grid, Intake SD grid with Date Attached from the Attachments section")
    @Test
    public void verifyInboxDateAttachedTest() {
        inboxItemModel = SOQLHelpers.getInboxWithDocumentInPast();

        LocalDateTime dateAddedBack = LocalDateTime.parse(SOQLHelpers.getDateAddedByInboxIdDocumentName(inboxItemModel.getId(), inboxItemModel.getFileName()), DateHelper.dateTimeFormat000);
        Instant instant = dateAddedBack.atZone(ZoneId.of("GMT")).toInstant();
        createdDate = LocalDate.ofInstant(instant, ZoneId.of("America/Panama"));
        dateAttached = LocalDateTime.ofInstant(instant, ZoneId.of("America/Panama")).format(DateTimeFormatter.ofPattern("dd-MMM-yyyy hh:mm a"));

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inboxItemModel, getOriginSdModel()))
                .add(new VerifyInboxCreatedDateFeature(inboxItemModel, getOriginSdModel()))
                .add(new AcceptSourceGroupAndOpenIntakeFeature(inboxItemModel, getOriginSdModel()))
                .add(new VerifyIntakeCreatedDateFeature(inboxItemModel, getOriginSdModel()))
                .trigger();
    }

    private SDDto getOriginSdModel() {
        return SDDto.builder()
                .fileName(inboxItemModel.getFileName())
                .createdDate(createdDate.toString())
                .dateAttached(dateAttached)
                .build();
    }
}
