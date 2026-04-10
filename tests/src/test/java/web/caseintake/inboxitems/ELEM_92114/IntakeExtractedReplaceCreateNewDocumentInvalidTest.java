package web.caseintake.inboxitems.ELEM_92114;

import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.CreateNewFileFromExistingIntakeMessageFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ReplaceExistingFileIntakeMessageFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySDDetailsIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeUploadedDocumentStatusFeature;
import domain.web.featuresimpl.caseintake.intakeitems.UploadOnIntakeUniqueFileFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyDefaultDocumentValidityStatusFeature;
import helpers.IntakeItemsHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.dto.InvalidSDJustificationDto;
import data.dto.SDDto;
import org.apache.commons.lang.StringUtils;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import repository.intake.ConsumerIntakeRecordDataRepo;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.StorageFileName.TAKEDA;
import static org.testng.Assert.assertEquals;

public class IntakeExtractedReplaceCreateNewDocumentInvalidTest extends CIBaseWebTest {

    private static final String WARNING = "Document with same name already exists. Do you wish to continue replacing the existing document?";
    private static final String JUSTIFICATION = RandomString.make(7);

    @TmsLinks({@TmsLink("ELEM-92702")})
    @Description("CI | Intake | Channel -> E2B | SD Grid | Document Status -> Extracted | Document Validity -> Invalid")
    @Test(groups = {"V6"})
    public void intakeExtractedReplaceCreateNewDocumentInvalidTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new UploadOnIntakeUniqueFileFeature(intake, getSDModel(), FileUtil.getFileFromEmailAttachmentsByName(TAKEDA))).trigger();
        new ConsumerIntakeRecordDataRepo().updateSDStatus(intake.getId(), DocumentExtractionStatusCIIB.EXTRACTED);

        add(new ChangeUploadedDocumentStatusFeature(intake, getSDModel(), true, getOtherModel()))
                .add(new ReplaceExistingFileIntakeMessageFeature(intake, FileUtil.getFileFromEmailAttachmentsByName(TAKEDA), WARNING))
                .add(new VerifyDefaultDocumentValidityStatusFeature(intake, getSDModel()))
                .add(new ChangeUploadedDocumentStatusFeature(intake, getSDModel(), true, getOtherModel()))
                .add(new CreateNewFileFromExistingIntakeMessageFeature(intake, FileUtil.getFileFromEmailAttachmentsByName(TAKEDA), WARNING))
                .add(new VerifySDDetailsIntakeFeature(intake, getSDModel(), newSDModel()))
                .add(new VerifyDefaultDocumentValidityStatusFeature(intake, newSDModel()))
                .triggerWithoutLogin();

        assertEquals(SOQLHelpers.getDocumentCountByIntakeID(intake.getId()), 2, "Count of documents is wrong!");
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(TAKEDA.getName())
                .build();
    }

    private InvalidSDJustificationDto getOtherModel() {
        return InvalidSDJustificationDto.builder()
                .other(JUSTIFICATION)
                .build();
    }

    private SDDto newSDModel() {
        return SDDto.builder()
                .fileName(StringUtils.replace(TAKEDA.getName(), ".pdf", "_v2.pdf"))
                .build();
    }
}
