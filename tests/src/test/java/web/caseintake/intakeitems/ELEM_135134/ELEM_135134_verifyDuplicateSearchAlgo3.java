package web.caseintake.intakeitems.ELEM_135134;

import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCIFeature;
import domain.web.featuresimpl.caseintake.duplicatesearch.ClickSearchButtonFeature;
import domain.web.featuresimpl.caseintake.duplicatesearch.LaunchDuplicateSearchFeature;
import domain.web.featuresimpl.caseintake.duplicatesearch.VerifyCaseNumberNotPresentInSearchResultsFeature;
import domain.web.featuresimpl.caseintake.duplicatesearch.VerifyCaseNumberPresentInSearchResultsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.EditPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenIntakeByIdFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.PatientComponentModel;
import org.testng.annotations.Test;
import utils.TestData;
import web.caseintake.CIBaseWebTest;

public class ELEM_135134_verifyDuplicateSearchAlgo3 extends CIBaseWebTest {

    private CaseComponentModel getCaseModel1() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-135134-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-135134-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private CaseComponentModel getCaseModel2() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-135134-CASE02").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-135134-CASE02").getCSR_NUMBER().get(0)))
                .build();
    }

    private CaseComponentModel getCaseModel3() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-135134-CASE03").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-135134-CASE03").getCSR_NUMBER().get(0)))
                .build();
    }

    private CaseComponentModel getCaseModel4() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-135134-CASE04").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-135134-CASE04").getCSR_NUMBER().get(0)))
                .build();
    }

    private CaseComponentModel getCaseModel5() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-135134-CASE05").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-135134-CASE05").getCSR_NUMBER().get(0)))
                .build();
    }

    private CaseComponentModel getCaseModel6() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-135134-CASE06").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-135134-CASE06").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-135134-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-135134-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .patientSubjectId("")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-135134")})
    @Description("PDM UAT | V6.5.1 | Duplicate Search - Algo-3 Validation")
    @Test(groups = {"ELEM-135134", "UAT", "V6.5.1"})
    public void ELEM_135134_verifyDuplicateSearchAlgo3() {

        add(new OpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new LaunchDuplicateSearchFeature()).triggerWithoutLogin();
        add(new ClickSearchButtonFeature()).triggerWithoutLogin();
        add(new VerifyCaseNumberPresentInSearchResultsFeature(getCaseModel1().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyCaseNumberPresentInSearchResultsFeature(getCaseModel2().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyCaseNumberNotPresentInSearchResultsFeature(getCaseModel3().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyCaseNumberNotPresentInSearchResultsFeature(getCaseModel4().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyCaseNumberNotPresentInSearchResultsFeature(getCaseModel5().getCaseNumber())).triggerWithoutLogin();
        add(new VerifyCaseNumberNotPresentInSearchResultsFeature(getCaseModel6().getCaseNumber())).triggerWithoutLogin();
        add(new CloseActiveSubtabInCIFeature()).triggerWithoutLogin();
        InboxComponentModel intake = getUpdatedIntakeModel();
        add(new EditPatientComponentFeature(intake, getPatientModel())).triggerWithoutLogin();
        add(new LaunchDuplicateSearchFeature()).triggerWithoutLogin();
        add(new ClickSearchButtonFeature()).triggerWithoutLogin();
        add(new VerifyCaseNumberPresentInSearchResultsFeature(getCaseModel5().getCaseNumber())).triggerWithoutLogin();
    }
}