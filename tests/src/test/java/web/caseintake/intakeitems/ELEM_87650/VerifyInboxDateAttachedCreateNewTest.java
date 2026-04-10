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
import lombok.SneakyThrows;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.io.File;
import java.nio.charset.Charset;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static org.testng.Assert.assertNotEquals;

public class VerifyInboxDateAttachedCreateNewTest extends CIBaseWebTest {

    private InboxComponentModel inbox;
    private LocalDate createdDate;
    private String dateAttached;
    private File originFile;
    private LocalDateTime dateAddedBack = LocalDateTime.now().plusDays(10);


    @TmsLinks({@TmsLink("ELEM-89460")})
    @Description("CI ->Inbox has document uploaded in the past (at least 1 day ago)->Upload another document with " +
            "the same name via Upload/Create New button-> Create Intake record-> Date Attached equals Created Date for all documents")
    @Test
    public void verifyInboxDateAttachedCreateNewTest() {
        inbox = SOQLHelpers.getInboxWithDocumentInPast();
        createTempFile();
        initDateTimeOfDocument(inbox.getFileName());
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, getOriginSdModel()))
                .add(new CreateNewFileFromExistingInboxFeature(inbox, originFile))
                .add(new VerifyInboxCreatedDateFeature(inbox, getOriginSdModel()))
                .trigger();

        initDateTimeOfDocument(getCreatedNewFile().getFileName());
        add(new VerifyInboxCreatedDateFeature(inbox, getCreatedNewFile()))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP1, getOriginSdModel().getFileName()))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP1, getCreatedNewFile().getFileName()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new VerifyIntakeCreatedDateFeature(inbox, getCreatedNewFile()))
                .triggerWithoutLogin();

        initDateTimeOfDocument(getOriginSdModel().getFileName());
        add(new VerifyIntakeCreatedDateFeature(inbox, getOriginSdModel()))
                .triggerWithoutLogin();

    }

    private SDDto getOriginSdModel() {
        return SDDto.builder()
                .fileName(inbox.getFileName())
                .createdDate(createdDate.toString())
                .dateAttached(dateAttached)
                .build();
    }

    private SDDto getCreatedNewFile() {
        return SDDto.builder()
                .fileName(StringUtils.substringBeforeLast(inbox.getFileName(), ".") + "_v2.pdf")
                .createdDate(createdDate.toString())
                .dateAttached(dateAttached)
                .build();
    }

    @SneakyThrows
    private void createTempFile() {
        originFile = new File(System.getProperty("user.dir") + File.separator + "target/" + inbox.getFileName());
        FileUtils.write(originFile, RandomString.make(5), Charset.defaultCharset());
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
