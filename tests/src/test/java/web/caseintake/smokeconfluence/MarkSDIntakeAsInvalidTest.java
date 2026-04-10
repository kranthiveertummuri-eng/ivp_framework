package web.caseintake.smokeconfluence;

import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import data.models.caseintake.InboxComponentModel;
import data.dto.InvalidSDJustificationDto;
import data.dto.SDDto;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.StorageFileName.CIOMS;
import static data.enums.caseintake.StorageFileName.TAKEDA;
import static utils.FileUtil.getSdModelByFileName;

public class MarkSDIntakeAsInvalidTest extends CIBaseWebTest {
    private final String JUSTIFICATION = RandomString.make(100);

    @TmsLink("15")
    @Description("Intake mark SD as Invalid")
    @Test
    public void markSDIntakeAsInvalidTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        SDDto sdDto1 = getSdModelByFileName(CIOMS);

        add(new UploadOnIntakeUniqueFileFeature(intakeItemModel, sdDto1, FileUtil.getFileFromEmailAttachmentsByName(CIOMS)))
                .add(new UploadOnIntakeUniqueFileFeature(intakeItemModel, sdDto1, FileUtil.getFileFromEmailAttachmentsByName(TAKEDA)))
                .add(new VerifyDefaultDocumentValidityStatusFeature(intakeItemModel, sdDto1))
                .add(new ChangeUploadedDocumentStatusFeature(intakeItemModel, sdDto1, true, getOtherModel()))
                .add(new VerifyDocumentValidityStatusFeature(intakeItemModel, sdDto1, getOtherModel()))
                .add(new ChangeUploadedDocumentStatusFeature(intakeItemModel, sdDto1, false, getValidModel()))
                .add(new VerifyDocumentValidityStatusFeature(intakeItemModel, sdDto1, getValidModel()))
                .trigger();
    }

    private InvalidSDJustificationDto getValidModel() {
        return InvalidSDJustificationDto.builder()
                .validJustification(JUSTIFICATION)
                .build();
    }

    private InvalidSDJustificationDto getOtherModel() {
        return InvalidSDJustificationDto.builder()
                .other(JUSTIFICATION)
                .build();
    }

}