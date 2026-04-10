package web.caseprocessing;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.enums.salesforce.SfAppName;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseNarrativeEditTranslationButtonFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseNarrativeTranslationButtonCPFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.NarrativeCaseCommentsModel;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

public class VerifyTranslationButtonCaseNarrativeCPTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-137509")})
    @Test(description = "[U] |Full IVP-True | Case Processing-Japan | Case Narrative | Verify translation button " +
            "ON\\OFF func and CRU operation on multilanguage fields",
            groups = {"ELEM-137509", "Smoke", "Japan"})
    public void verifyTranslationButtonCaseNarrativeCP() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        NarrativeCaseCommentsModel caseCommentsModel = NarrativeCaseCommentsModel.builder()
                .caseNarrative("Case Narrative Initial")
                .reporterComment("Reporter Comment Initial")
                .senderComment("Sender Comment Initial")
                .analysisOfSimilarEvents("Analysis of Similar Events Initial")
                .narrativeSupplement("Narrative Supplement Initial")
                .companyComments("Company Comments Initial")
                .build();

        NarrativeCaseCommentsModel caseCommentsModelUpdate = NarrativeCaseCommentsModel.builder()
                .caseNarrative("Case Narrative Updated")
                .reporterComment("Reporter Comment Updated")
                .senderComment("Sender Comment Updated")
                .analysisOfSimilarEvents("Analysis of Similar Events Updated")
                .narrativeSupplement("Narrative Supplement Updated")
                .companyComments("Company Comments Updated")
                .build();

        APIPageFactory.getAPIInsert()
                .createCase(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR, CountrySnowflake.JP, CaseTypeSnowflake.SOLICITED.getCode(), CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized(),
                        PeriodicReportingCaseTypeSnowflake.CT_SPON.getLabelLocalized());
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR, SfAppName.CASE_PROCESSING))
                .add(new NavigateToCase(TestContext.getCaseId()))
                .add(new VerifyCaseNarrativeTranslationButtonCPFeature(caseCommentsModel))
                .add(new VerifyCaseNarrativeEditTranslationButtonFeature(caseCommentsModelUpdate))
             //   .add(new VerifyNarrativeAllFieldsFeature(caseCommentsModelUpdate))
                .triggerWithoutLogin();
    }
}
