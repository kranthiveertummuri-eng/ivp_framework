package web.caseintake.inboxitems.ELEM_92114;

import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.UploadUniqueFileIntakeToasterMessageFeature;
import domain.web.featuresimpl.caseintake.intakeitems.UploadOnIntakeUniqueFileFeature;
import helpers.IntakeItemsHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;

import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import repository.intake.ConsumerIntakeRecordDataRepo;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.StorageFileName.TAKEDA;
import static org.testng.Assert.assertEquals;

public class IntakeExtractedReplaceCreateNewDocumentValidTest extends CIBaseWebTest {

    private final static String WARNING = "SD with such name has been already processed by the system. Please try uploading a document with a different name.";

    @TmsLinks({@TmsLink("ELEM-92701"), @TmsLink("ELEM-92705")})
    @Description("CI | Intake | Channel -> E2B | SD Grid | Document Status -> Extracted/Complete | Document Validity -> Valid")
    @Test(groups = {"V6"})
    public void intakeExtractedReplaceCreateNewDocumentValidTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new UploadOnIntakeUniqueFileFeature(intake, getSDModel(), FileUtil.getFileFromEmailAttachmentsByName(TAKEDA))).trigger();
        new ConsumerIntakeRecordDataRepo().updateSDStatus(intake.getId(), DocumentExtractionStatusCIIB.EXTRACTED);
        add(new UploadUniqueFileIntakeToasterMessageFeature(intake, WARNING, List.of(FileUtil.getFileFromEmailAttachmentsByName(TAKEDA)))).triggerWithoutLogin();

        assertEquals(SOQLHelpers.getDocumentCountByIntakeID(intake.getId()), 1, "Count of documents is wrong!");

        new ConsumerIntakeRecordDataRepo().updateSDStatus(intake.getId(), DocumentExtractionStatusCIIB.COMPLETE);
        add(new UploadUniqueFileIntakeToasterMessageFeature(intake, WARNING, List.of(FileUtil.getFileFromEmailAttachmentsByName(TAKEDA)))).triggerWithoutLogin();

        assertEquals(SOQLHelpers.getDocumentCountByIntakeID(intake.getId()), 1, "Count of documents is wrong!");
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(TAKEDA.getName())
                .build();
    }

    private SDDto newSDModel() {
        return SDDto.builder()
                .fileName(StringUtils.replace(TAKEDA.getName(), ".pdf", "_v2.pdf"))
                .build();
    }
}
