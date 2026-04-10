package web.caseintake.intakeitems.ELEM_62171;

import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.dto.InvalidSDJustificationDto;
import data.dto.SDDto;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyMarkingDocumentAsInvalidModalWindowTest extends CIBaseWebTest {
    private static final String JUSTIFICATION = RandomString.make(5);

    @TmsLinks({@TmsLink("ELEM-64089"), @TmsLink("ELEM-61512"), @TmsLink("ELEM-64090"),
            @TmsLink("ELEM-64677"), @TmsLink("ELEM-64678"), @TmsLink("ELEM-64682")})
    @Description("Verify modal window for Invalid Justification feature")
    @Test
    public void verifyInvalidIJustificationModalWindowTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        SDDto sdDto1 = getSdModelByFileName(CIOMS);

        add(new UploadOnIntakeUniqueFileFeature(intakeItemModel, sdDto1, FileUtil.getFileFromEmailAttachmentsByName(CIOMS)))
                .add(new VerifyInvalidJustificationSDModalWindowFeature(intakeItemModel, sdDto1, getOtherModel()))
                .add(new VerifyEditJustificationSDModalWindowFeature(intakeItemModel, sdDto1, getOtherModel()))
                .add(new ChangeUploadedDocumentStatusFeature(intakeItemModel, sdDto1, false, getValidModel()))
                .add(new VerifyEditJustificationSDModalWindowFeature(intakeItemModel, sdDto1, getValidModel()))
                .add(new ChangeUploadedDocumentStatusFeature(intakeItemModel, sdDto1, true, getNotRequiredModel()))
                .add(new VerifyEditJustificationSDModalWindowFeature(intakeItemModel, sdDto1, getNotRequiredModel()))
                .add(new ChangeUploadedDocumentStatusFeature(intakeItemModel, sdDto1, false, getValidModel()))
                .add(new MarkIntakeAsInvalidOtherFeature(intakeItemModel))
                .add(new VerifyDisabledEditJustificationSDModalWindowFeature(intakeItemModel, sdDto1, getValidModel()))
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

    private InvalidSDJustificationDto getNotRequiredModel() {
        return InvalidSDJustificationDto.builder()
                .notRequired(JUSTIFICATION)
                .build();
    }

}