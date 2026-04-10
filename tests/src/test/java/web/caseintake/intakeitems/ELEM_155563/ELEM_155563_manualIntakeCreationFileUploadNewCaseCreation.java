package web.caseintake.intakeitems.ELEM_155563;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.Status;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.intakeitems.CreateIntakeManuallyFeature;
import domain.web.featuresimpl.caseintake.intakeitems.UploadOnIntakeUniqueFileFeature;
import domain.web.featuresimpl.chromium.ClickOnCreateCaseFromWithProceedAnywayForCIModeFeature;
import domain.web.featuresimpl.chromium.VerifyIntakeStatus;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.DateHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.dto.SDDto;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.FileUtil;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import static data.enums.caseintake.StorageFileName.TAKEDA;

public class ELEM_155563_manualIntakeCreationFileUploadNewCaseCreation extends NoLoginWebTest {

    private InitialFollowUpComponentModel initialFollowUpModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_155563() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        initialFollowUpModel = InitialFollowUpComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-155563")})
    @Description("Japan | CI | Manual Intake Creation -> File Upload -> New Case Creation")
    @Test(groups = {"ELEM-155563", "Smoke", "V7.2", "Japan", "CI"})
    public void ELEM_155563_manualIntakeCreationFileUploadNewCaseCreation() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeManuallyFeature(initialFollowUpModel)).trigger();
        InboxComponentModel intake = getUpdatedIntakeModel();
        add(new UploadOnIntakeUniqueFileFeature(intake, getSDModel(), FileUtil.getFileFromEmailAttachmentsByName(TAKEDA))).trigger();
        add(new ClickOnCreateCaseFromWithProceedAnywayForCIModeFeature()).trigger();
        add(new VerifyIntakeStatus(Status.PENDING_AS_INITIAL.getName())).trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .fileName(TAKEDA.getName())
                .build();
    }
}