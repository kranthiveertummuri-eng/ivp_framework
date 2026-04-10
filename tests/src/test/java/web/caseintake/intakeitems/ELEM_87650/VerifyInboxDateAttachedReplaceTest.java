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
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import static org.testng.Assert.assertNotEquals;

public class VerifyInboxDateAttachedReplaceTest extends CIBaseWebTest {

    private InboxComponentModel inboxItemModel;
    private LocalDate createdDate;
    private String dateAttached;
    private File originFile;
    private LocalDateTime dateAddedBack = LocalDateTime.now().plusDays(10);

    @TmsLinks({@TmsLink("ELEM-89458")})
    @Description("CI -> Inbox has document uploaded is past (at least 1 day ago)-> Upload another document with " +
            "the same name via Upload/Replace buttons -> CreatedDate is changed accordingly")
    @Test
    public void verifyInboxDateAttachedReplaceTest() {
        inboxItemModel = SOQLHelpers.getInboxWithTakedaDocumentInPast();
        createTempTakedaFile();
        initDateTimeOfDocument();
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inboxItemModel, getOriginSdModel()))
                .add(new ReplaceExistingFileInboxFeature(inboxItemModel, originFile))
                .trigger();

        initDateTimeOfDocument();
        add(new VerifyInboxCreatedDateFeature(inboxItemModel, getReplacedSdModel()))
                .add(new AcceptSourceGroupAndOpenIntakeFeature(inboxItemModel, getReplacedSdModel()))
                .add(new VerifyIntakeCreatedDateFeature(inboxItemModel, getReplacedSdModel()))
                .triggerWithoutLogin();
    }

    private SDDto getOriginSdModel() {
        return SDDto.builder()
                .fileName(inboxItemModel.getFileName())
                .createdDate(createdDate.toString())
                .dateAttached(dateAttached)
                .build();
    }

    private SDDto getReplacedSdModel() {
        return SDDto.builder()
                .fileName(inboxItemModel.getFileName())
                .createdDate(createdDate.toString())
                .dateAttached(dateAttached)
                .build();
    }

    @SneakyThrows
    private void createTempTakedaFile() {
        Files.copy(Paths.get("src/test/resources/Takeda.pdf"), Paths.get("target/Takeda.pdf"), StandardCopyOption.REPLACE_EXISTING);
        originFile = new File(System.getProperty("user.dir") + File.separator + "target/" + "Takeda.pdf");
    }

    private void initDateTimeOfDocument() {
        assertNotEquals(dateAddedBack, LocalDateTime.parse(SOQLHelpers.getDateAddedByInboxIdDocumentName(inboxItemModel.getId(), inboxItemModel.getFileName()), DateHelper.dateTimeFormat000), "Date attached value is not updated");
        LocalDateTime dateAddedBack = LocalDateTime.parse(SOQLHelpers.getDateAddedByInboxIdDocumentName(inboxItemModel.getId(), inboxItemModel.getFileName()), DateHelper.dateTimeFormat000);
        Instant instant = dateAddedBack.atZone(ZoneId.of("GMT")).toInstant();
        createdDate = LocalDate.ofInstant(instant, ZoneId.of("America/Panama"));
        dateAttached = LocalDateTime.ofInstant(instant, ZoneId.of("America/Panama")).format(DateTimeFormatter.ofPattern("dd-MMM-yyyy hh:mm a"));
    }
}
