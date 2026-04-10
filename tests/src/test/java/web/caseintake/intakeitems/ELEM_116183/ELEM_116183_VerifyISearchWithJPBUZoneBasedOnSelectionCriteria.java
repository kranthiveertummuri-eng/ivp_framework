package web.caseintake.intakeitems.ELEM_116183;

import data.dto.DuplicateSearchResultsDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import utils.TestData;
import web.caseintake.CIBaseWebTest;

public class ELEM_116183_VerifyISearchWithJPBUZoneBasedOnSelectionCriteria extends CIBaseWebTest {
    private CaseComponentModel PMAlgoCaseModel;
    private IntakeComponentModel PMAlgoIntakeModel;
    private CaseComponentModel PMNISAlgoCaseModel;
    private IntakeComponentModel PMNISAlgoIntakeModel;
    private CaseComponentModel CTAlgoCaseModel;
    private IntakeComponentModel CTAlgoIntakeModel;
    public String initialReceiptDate = "2022-12-01";
    public String PMPercentageResult = "87.5";
    public String PMNISPercentageResult = "87.5";
    public String CTPercentageResult = "100";
    private DuplicateSearchResultsDto DupSearchResultsDtoPM;
    private DuplicateSearchResultsDto DupSearchResultsDtoPMNIS;
    private DuplicateSearchResultsDto DupSearchResultsDtoCT;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_116180() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        PMAlgoCaseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-116183-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-116183-CASE01").getCSR_NUMBER().get(0)))
                .build();

        PMAlgoIntakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-116183-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-116183-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        PMNISAlgoCaseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-116183-CASE02").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-116183-CASE02").getCSR_NUMBER().get(0)))
                .build();

        PMNISAlgoIntakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-116183-INTAKE02").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-116183-INTAKE02").getINTAKE_NUMBER().get(0)))
                .build();

        CTAlgoCaseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-116183-CASE03").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-116183-CASE03").getCSR_NUMBER().get(0)))
                .build();

        CTAlgoIntakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-116183-INTAKE03").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-116183-INTAKE03").getINTAKE_NUMBER().get(0)))
                .build();

        DupSearchResultsDtoPM = DuplicateSearchResultsDto.builder()
                .caseNumber(PMAlgoCaseModel.getCaseNumber())
                .initialReceiptDate(initialReceiptDate)
                .percentageResult(PMPercentageResult)
                .build();

        DupSearchResultsDtoPMNIS = DuplicateSearchResultsDto.builder()
                .caseNumber(PMNISAlgoCaseModel.getCaseNumber())
                .initialReceiptDate(initialReceiptDate)
                .percentageResult(PMNISPercentageResult)
                .build();

        DupSearchResultsDtoCT = DuplicateSearchResultsDto.builder()
                .caseNumber(CTAlgoCaseModel.getCaseNumber())
                .initialReceiptDate(initialReceiptDate)
                .percentageResult(CTPercentageResult)
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-116183")})
    @Description("CI Only | Japan | Duplicate search |iSearch (CT, PM & PMNIS) | Verify iSearch with JP BU Zone should be able to displays all the records as per selection criteria\n")
    @Test(groups = {"ELEM-116183", "Smoke", "V7", "Japan", "CI", "Duplicate Search"})
    public void ELEM_116183_VerifyISearchWithJPBUZoneBasedOnSelectionCriteria() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        add(new OpenIntakeByIdFeature(PMAlgoIntakeModel.getIntakeId(), PMAlgoIntakeModel)).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        add(new LaunchDuplicateSearch()).triggerWithoutLogin();
        add(new PerformSearchOnDuplicateSearchPageFeature()).triggerWithoutLogin();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(PMAlgoCaseModel.getCaseNumber())).triggerWithoutLogin();
        add(new VerifyResultsOnDuplicateSearchGridFeature(DupSearchResultsDtoPM)).triggerWithoutLogin();

        add(new OpenIntakeByIdFeature(PMNISAlgoIntakeModel.getIntakeId(), PMNISAlgoIntakeModel)).triggerWithoutLogin();
        add(new LaunchDuplicateSearch()).triggerWithoutLogin();
        add(new PerformSearchOnDuplicateSearchPageFeature()).triggerWithoutLogin();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(PMNISAlgoCaseModel.getCaseNumber())).triggerWithoutLogin();
        add(new VerifyResultsOnDuplicateSearchGridFeature(DupSearchResultsDtoPMNIS)).triggerWithoutLogin();

        add(new OpenIntakeByIdFeature(CTAlgoIntakeModel.getIntakeId(), CTAlgoIntakeModel)).triggerWithoutLogin();
        add(new LaunchDuplicateSearch()).triggerWithoutLogin();
        add(new PerformSearchOnDuplicateSearchPageFeature()).triggerWithoutLogin();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(CTAlgoCaseModel.getCaseNumber())).triggerWithoutLogin();
        add(new VerifyResultsOnDuplicateSearchGridFeature(DupSearchResultsDtoCT)).triggerWithoutLogin();
    }
}
