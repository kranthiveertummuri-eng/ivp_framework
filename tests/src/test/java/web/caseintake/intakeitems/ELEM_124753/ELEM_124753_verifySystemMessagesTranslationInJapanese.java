package web.caseintake.intakeitems.ELEM_124753;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import domain.web.featuresimpl.caseintake.duplicatesearch.LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerificationFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenIntakeByIdFeature;
import domain.web.featuresimpl.globalheader.VerifyNoticePopupDisplayedFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.Test;
import utils.TestContext;
import utils.TestData;
import web.caseintake.CIBaseWebTest;

public class ELEM_124753_verifySystemMessagesTranslationInJapanese extends CIBaseWebTest {

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-124753-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-124753-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-124753-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-124753-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-124753")})
    @Description("UI | FCCM JAPAN |Full IVP=False |Active| Verify system messages translation in Japanese")
    @Test(groups = {"ELEM-124753", "Smoke", "V7", "Japan", "CI"})
    public void ELEM_124753_verifySystemMessagesTranslationInJapanese() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        add(new OpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerificationFeature(getCaseModel().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyNoticePopupDisplayedFeature()).triggerWithoutLogin();
    }
}