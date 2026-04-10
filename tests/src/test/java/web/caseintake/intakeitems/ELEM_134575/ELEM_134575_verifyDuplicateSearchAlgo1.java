package web.caseintake.intakeitems.ELEM_134575;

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

public class ELEM_134575_verifyDuplicateSearchAlgo1 extends CIBaseWebTest {

    private CaseComponentModel getCaseModel1() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-134575-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-134575-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private CaseComponentModel getCaseModel2() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-134575-CASE02").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-134575-CASE02").getCSR_NUMBER().get(0)))
                .build();
    }

    private CaseComponentModel getCaseModel3() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-134575-CASE03").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-134575-CASE03").getCSR_NUMBER().get(0)))
                .build();
    }

    private CaseComponentModel getCaseModel4() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-134575-CASE04").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-134575-CASE04").getCSR_NUMBER().get(0)))
                .build();
    }

    private CaseComponentModel getCaseModel5() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-134575-CASE05").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-134575-CASE05").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-134575-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-134575-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-134575")})
    @Description("PDM UAT | V6.5.1 | Duplicate Search - Algo-1 Validation")
    @Test(groups = {"ELEM-134575", "UAT", "V6.5.1"})
    public void ELEM_134575_verifyDuplicateSearchAlgo1() {

        add(new OpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new LaunchDuplicateSearchFeature()).triggerWithoutLogin();
        add(new ClickSearchButtonFeature()).triggerWithoutLogin();
        add(new VerifyCaseNumberPresentInSearchResultsFeature(getCaseModel1().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyCaseNumberPresentInSearchResultsFeature(getCaseModel2().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyCaseNumberPresentInSearchResultsFeature(getCaseModel4().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyCaseNumberNotPresentInSearchResultsFeature(getCaseModel5().getCaseNumber())).triggerWithoutLogin();
        add(new CheckIncludeMappedCategoriesFeature()).triggerWithoutLogin();
        add(new ClickSearchButtonFeature()).triggerWithoutLogin();
        add(new VerifyCaseNumberPresentInSearchResultsFeature(getCaseModel3().getCaseNumber())).triggerWithoutLogin();
    }
}