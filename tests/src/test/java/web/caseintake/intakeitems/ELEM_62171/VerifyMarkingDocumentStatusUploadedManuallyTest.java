package web.caseintake.intakeitems.ELEM_62171;

import data.dto.InvalidSDJustificationDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import helpers.IntakeItemsHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.salesforce.NoLoginWebTest;

import static data.enums.caseintake.StorageFileName.CIOMS;
import static data.enums.caseintake.StorageFileName.TAKEDA;
import static data.picklists.CountrySnowflake.US;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyMarkingDocumentStatusUploadedManuallyTest extends NoLoginWebTest {
    private final String JUSTIFICATION = RandomString.make(120);

    @TmsLinks({@TmsLink("ELEM-60949"), @TmsLink("ELEM-60950"), @TmsLink("ELEM-61039"), @TmsLink("ELEM-61067"),
            @TmsLink("ELEM-61068"), @TmsLink("ELEM-61069"), @TmsLink("ELEM-61693"), @TmsLink("ELEM-63855"),
            @TmsLink("ELEM-63856")})
    @Description("To mark manually uploaded file as Invalid (Valid) and hide (make visible) it on Attachment section")
    @Test(groups = {"ELEM-60949", "ELEM-60950", "ELEM-61039", "ELEM-61068", "ELEM-61067", "ELEM-61069", "ELEM-61693",
            "ELEM-63855", "ELEM-63856", "Sanity", "SanityV7"})
    public void verifyInvalidIntakeDocumentUploadedManuallyTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();

        SDDto sdDto1 = getSdModelByFileName(CIOMS);
        SDDto sdDto2 = getSdModelByFileName(TAKEDA);

        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE))
                .add(new UploadOnIntakeUniqueFileFeature(intakeItemModel, sdDto1, FileUtil.getFileFromEmailAttachmentsByName(CIOMS)))
                .add(new UploadOnIntakeUniqueFileFeature(intakeItemModel, sdDto1, FileUtil.getFileFromEmailAttachmentsByName(TAKEDA)))
                .add(new VerifyDefaultDocumentValidityStatusFeature(intakeItemModel, sdDto1))
                .add(new ChangeUploadedDocumentStatusFeature(intakeItemModel, sdDto1, true, getOtherModel()))
                .add(new VerifyDocumentValidityStatusFeature(intakeItemModel, sdDto1, getOtherModel()))
                .add(new ChangeUploadedDocumentStatusFeature(intakeItemModel, sdDto1, false, getValidModel()))
                .add(new VerifyDocumentValidityStatusFeature(intakeItemModel, sdDto1, getValidModel()))
                .add(new ChangeUploadedDocumentStatusFeature(intakeItemModel, sdDto2, true, getOtherModel()))
                .add(new FillCaseOverviewComponentFeature(intakeItemModel, CaseComponentModel.builder().countryOfIncidence(US).build()))
                .add(new CreateNewCaseFromIntakeFeature(intakeItemModel))
                .trigger();

        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intakeItemModel.getId());

        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getId()))
                .add(new VerifyAttachmentIsPresentInTheGrid(false, sdDto2.getFileName()))
                .add(new VerifyAttachmentIsPresentInTheGrid(true, sdDto1.getFileName()))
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