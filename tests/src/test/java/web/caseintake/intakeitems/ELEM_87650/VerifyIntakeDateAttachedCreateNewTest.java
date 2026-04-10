package web.caseintake.intakeitems.ELEM_87650;

import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.CreateNewFileFromExistingIntakeFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyIntakeCreatedDateFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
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

import static org.testng.Assert.assertNotEquals;

public class VerifyIntakeDateAttachedCreateNewTest extends CIBaseWebTest {

    private InboxComponentModel intake;
    private LocalDate createdDate;
    private String dateAttached;
    private File originFile;
    private LocalDateTime dateAddedBack = LocalDateTime.now().plusDays(10);

    @TmsLinks({@TmsLink("ELEM-89461")})
    @Description("CI -> Intake has document uploaded in the past (at least 1 day ago)-> Upload another document with " +
            "the same name via Upload/Create New buttons -> CreatedDate for the new document has the current date")
    @Test
    public void verifyIntakeDateAttachedCreateNewTest() {
        intake = SOQLHelpers.getIntakeWithTakedaDocumentInPast(AppUser.US_GLOBAL_INTAKE_USER_1.getUsername());
        createTempFile();
        initDateTimeOfDocument(intake.getFileName());

        add(new VerifyIntakeCreatedDateFeature(intake, getOriginSdModel()))
                .add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new CreateNewFileFromExistingIntakeFeature(intake, originFile))
                .add(new VerifyIntakeCreatedDateFeature(intake, getOriginSdModel()))
                .trigger();

        initDateTimeOfDocument(getCreatedNewModel().getFileName());
        add(new VerifyIntakeCreatedDateFeature(intake, getCreatedNewModel()))
                .triggerWithoutLogin();
    }

    private SDDto getOriginSdModel() {
        return SDDto.builder()
                .fileName(intake.getFileName())
                .createdDate(createdDate.toString())
                .dateAttached(dateAttached)
                .build();
    }

    private SDDto getCreatedNewModel() {
        return SDDto.builder()
                .fileName(StringUtils.substringBeforeLast(intake.getFileName(), ".") + "_v2.pdf")
                .createdDate(createdDate.toString())
                .dateAttached(dateAttached)
                .build();
    }

    @SneakyThrows
    private void createTempFile() {
        originFile = new File(System.getProperty("user.dir") + File.separator + "target/" + intake.getFileName());
        FileUtils.write(originFile, RandomString.make(5), Charset.defaultCharset());
    }

    private void initDateTimeOfDocument(String fileName) {
        assertNotEquals(dateAddedBack, LocalDateTime.parse(SOQLHelpers.getDateAddedByIntakeIdDocumentName(intake.getId(), fileName), DateHelper.dateTimeFormat000), "Date attached is not changed");
        dateAddedBack = LocalDateTime.parse(SOQLHelpers.getDateAddedByIntakeIdDocumentName(intake.getId(), fileName), DateHelper.dateTimeFormat000);
        Instant instant = dateAddedBack.atZone(ZoneId.of("GMT")).toInstant();
        createdDate = LocalDate.ofInstant(instant, ZoneId.of("America/Panama"));
        dateAttached = LocalDateTime.ofInstant(instant, ZoneId.of("America/Panama")).format(DateTimeFormatter.ofPattern("dd-MMM-yyyy hh:mm a"));
    }
}
