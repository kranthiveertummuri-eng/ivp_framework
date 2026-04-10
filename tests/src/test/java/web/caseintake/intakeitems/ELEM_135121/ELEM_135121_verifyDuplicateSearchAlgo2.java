package web.caseintake.intakeitems.ELEM_135121;

import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.caseintake.duplicatesearch.*;
import domain.web.featuresimpl.caseintake.intakeitems.OpenIntakeByIdFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.Test;
import utils.TestData;
import web.caseintake.CIBaseWebTest;

public class ELEM_135121_verifyDuplicateSearchAlgo2 extends CIBaseWebTest {

    private CaseComponentModel getCaseModel1() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-135121-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-135121-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private CaseComponentModel getCaseModel2() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-135121-CASE02").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-135121-CASE02").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-135121-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-135121-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-135121")})
    @Description("PDM UAT | V6.5.1 | Duplicate Search - Algo-2 Validation")
    @Test(groups = {"ELEM-135121", "UAT", "V6.5.1"})
    public void ELEM_135121_verifyDuplicateSearchAlgo2() {

        add(new OpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new LaunchDuplicateSearchFeature()).triggerWithoutLogin();
        add(new ClickSearchButtonFeature()).triggerWithoutLogin();
        add(new VerifyCaseNumberPresentInSearchResultsFeature(getCaseModel1().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyCaseNumberNotPresentInSearchResultsFeature(getCaseModel2().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyTimeoutErrorNotDisplayedFeature()).triggerWithoutLogin();
    }
}