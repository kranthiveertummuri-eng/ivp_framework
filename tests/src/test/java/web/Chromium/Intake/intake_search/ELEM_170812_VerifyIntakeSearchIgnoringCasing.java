package web.Chromium.Intake.intake_search;

import data.dto.DuplicateSearchReferencesDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.chromium.CreateCaseFromIntakeWithProceedAnywayFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.E2bFormUtil;
import utils.TestContext;
import utils.TestData;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

public class ELEM_170812_VerifyIntakeSearchIgnoringCasing extends NoLoginWebTest {

    private String intakeNumber;
    private DuplicateSearchReferencesDto referenceComponentModelUpperCase;
    private DuplicateSearchReferencesDto referenceComponentModelLowerCase;
    private DuplicateSearchReferencesDto referenceComponentModelMixedCase;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_170812() {
        intakeNumber = String.valueOf(TestData.csvMap.get("ELEM-170812-INTAKE01").getINTAKE_NUMBER().get(0));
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

    @TmsLinks({@TmsLink("ELEM-170812")})
    @Description("FULL IVP | Intake Search | Search on Case Number field to ignore casing")
    @Test(groups = {"ELEM-170812", "Sanity", "English", "V9", "Chromium"})
    public void ELEM_170812_VerifyIntakeSearchIgnoringCasing() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new OpenIntakeSearchPageFeature()).trigger();
        add(new FillReferencesInfoOnIntakeSearchFeature(referenceComponentModelUpperCase)).trigger();
        add(new PerformSearchOnIntakeSearchPageUntillRecordIsShownFeature(intakeNumber)).trigger();
        add(new VerifyIntakeDisplayedOnIntakeSearchFeature(intakeNumber)).trigger();
        add(new FillReferencesInfoOnIntakeSearchFeature(referenceComponentModelLowerCase)).trigger();
        add(new PerformSearchOnIntakeSearchPageUntillRecordIsShownFeature(intakeNumber)).trigger();
        add(new VerifyIntakeDisplayedOnIntakeSearchFeature(intakeNumber)).trigger();
        add(new FillReferencesInfoOnIntakeSearchFeature(referenceComponentModelMixedCase)).trigger();
        add(new PerformSearchOnIntakeSearchPageUntillRecordIsShownFeature(intakeNumber)).trigger();
        add(new VerifyIntakeDisplayedOnIntakeSearchFeature(intakeNumber)).trigger();

        File inputFile = E2bFormUtil.getUniqueE2bCollectForm("E2B_Collect_40prod_40ev.xml");
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(inboxItemModel.getId(), true)).trigger();

        add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, TestContext.getAppUser().getName())).trigger();
        add(new CreateCaseFromIntakeWithProceedAnywayFeature()).trigger();
        String caseNumber = TestContext.getCaseNumber();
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
        String intakeNumber = TestContext.getIntakeNumber();
        add(new OpenIntakeSearchPageFeature()).trigger();
        add(new FillReferencesInfoOnIntakeSearchFeature(referenceComponentModelUpperCase)).trigger();
        add(new PerformSearchOnIntakeSearchPageUntillRecordIsShownFeature(intakeNumber)).trigger();
        add(new VerifyIntakeDisplayedOnIntakeSearchFeature(intakeNumber)).trigger();
        add(new FillReferencesInfoOnIntakeSearchFeature(referenceComponentModelLowerCase)).trigger();
        add(new PerformSearchOnIntakeSearchPageUntillRecordIsShownFeature(intakeNumber)).trigger();
        add(new VerifyIntakeDisplayedOnIntakeSearchFeature(intakeNumber)).trigger();
        add(new FillReferencesInfoOnIntakeSearchFeature(referenceComponentModelMixedCase)).trigger();
        add(new PerformSearchOnIntakeSearchPageUntillRecordIsShownFeature(intakeNumber)).trigger();
        add(new VerifyIntakeDisplayedOnIntakeSearchFeature(intakeNumber)).trigger();
    }
}