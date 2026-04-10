package web.caseintake.smoke.invalidFeature;

import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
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

public class VerifyMarkingDocumentStatusUploadedManuallyTest extends CIBaseWebTest {
    private final String JUSTIFICATION = RandomString.make(100);

    @Description("To mark manually uploaded file as Invalid (Valid) and hide (make visible) it on Attachment section")
    @Test
    public void verifyInvalidIntakeDocumentUploadedManuallyTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();

        SDDto sdDto1 = getSdModelByFileName(CIOMS);
        SDDto sdDto2 = getSdModelByFileName(TAKEDA);

        add(new UploadOnIntakeUniqueFileFeature(intakeItemModel, sdDto1, FileUtil.getFileFromEmailAttachmentsByName(CIOMS)))
                .add(new UploadOnIntakeUniqueFileFeature(intakeItemModel, sdDto1, FileUtil.getFileFromEmailAttachmentsByName(TAKEDA)))
                .add(new VerifyDefaultDocumentValidityStatusFeature(intakeItemModel, sdDto1))
                .add(new ChangeUploadedDocumentStatusFeature(intakeItemModel, sdDto1, true, getOtherModel()))
                .add(new VerifyDocumentValidityStatusFeature(intakeItemModel, sdDto1, getOtherModel()))
                .add(new ChangeUploadedDocumentStatusFeature(intakeItemModel, sdDto1, false, getValidModel()))
                .add(new VerifyDocumentValidityStatusFeature(intakeItemModel, sdDto1, getValidModel()))
                .add(new ChangeUploadedDocumentStatusFeature(intakeItemModel, sdDto2, true, getValidModel()))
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