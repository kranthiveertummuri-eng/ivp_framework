package web.Chromium.Intake.intake_search;

import data.dto.DuplicateSearchReferencesDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.FillReferencesInfoOnIntakeSearchFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenIntakeSearchPageFeature;
import domain.web.featuresimpl.caseintake.intakeitems.PerformSearchOnIntakeSearchPageUntillRecordIsShownFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeDisplayedOnIntakeSearchFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_170861_JP_VerifyIntakeSearchIgnoringCasing extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private DuplicateSearchReferencesDto referenceComponentModelUpperCase;
    private DuplicateSearchReferencesDto referenceComponentModelLowerCase;
    private DuplicateSearchReferencesDto referenceComponentModelMixedCase;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158604() {
        intakeModel = IntakeComponentModel.builder()
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-170812-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        String caseNumber = TestData.csvMap.get("ELEM-170812-INTAKE01").getCSR_NUMBER().get(0);
        referenceComponentModelUpperCase = DuplicateSearchReferencesDto.builder()
                .caseNumber(caseNumber.toUpperCase())
                .build();
        referenceComponentModelLowerCase = DuplicateSearchReferencesDto.builder()
                .caseNumber(caseNumber.toLowerCase())
                .build();
        String caseInMixedCase = caseNumber.substring(0, 9).toLowerCase() + caseNumber.substring(9).toUpperCase();
        referenceComponentModelMixedCase = DuplicateSearchReferencesDto.builder()
                .caseNumber(caseInMixedCase)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-170861")})
    @Description("JAPAN | FULL IVP | Intake Search | Search on Case Number field to ignore casing")
    @Test(groups = {"ELEM-170861", "Sanity", "Japan", "V9", "Chromium"})
    public void ELEM_170861_JP_VerifyIntakeSearchIgnoringCasing() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new OpenIntakeSearchPageFeature()).trigger();
        add(new FillReferencesInfoOnIntakeSearchFeature(referenceComponentModelUpperCase)).trigger();
        add(new PerformSearchOnIntakeSearchPageUntillRecordIsShownFeature(intakeModel.getIntakeNumber())).trigger();
        add(new VerifyIntakeDisplayedOnIntakeSearchFeature(intakeModel.getIntakeNumber())).trigger();
        add(new FillReferencesInfoOnIntakeSearchFeature(referenceComponentModelLowerCase)).trigger();
        add(new PerformSearchOnIntakeSearchPageUntillRecordIsShownFeature(intakeModel.getIntakeNumber())).trigger();
        add(new VerifyIntakeDisplayedOnIntakeSearchFeature(intakeModel.getIntakeNumber())).trigger();
        add(new FillReferencesInfoOnIntakeSearchFeature(referenceComponentModelMixedCase)).trigger();
        add(new PerformSearchOnIntakeSearchPageUntillRecordIsShownFeature(intakeModel.getIntakeNumber())).trigger();
        add(new VerifyIntakeDisplayedOnIntakeSearchFeature(intakeModel.getIntakeNumber())).trigger();
    }
}