package web.Chromium.Intake.duplicate_search.ELEM_170604;

import com.github.javafaker.Faker;
import data.dto.DuplicateSearchResultsDto;
import data.dto.DuplicateSearchScreenDto;
import data.enums.AppUser;
import data.enums.caseintake.DuplicateSearchResultColumns;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ReportersComponentModel;
import data.picklists.AgeUnit;
import data.picklists.CountrySnowflake;
import data.picklists.Gender;
import data.picklists.ReferenceTypeSnowflake;
import db.models.RefMedDraSynMappingModel;
import db.objects.RefMedDraSynMappingSnowflake;
import domain.web.featuresimpl.api.UpdateReporter;
import domain.web.featuresimpl.caseintake.duplicatesearch.VerifyCaseNumberPresentInSearchResultsFeature;
import domain.web.featuresimpl.caseintake.duplicatesearch.VerifyDuplicateSearchResultGridHaveColumns;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.util.List;

import static data.constans.UIStrings.*;
import static data.enums.caseintake.EventEncodingTerms.FEVER;

public class ELEM_170604_VerifyCaseCategoryShouldAppearInSearchResultGrid extends NoLoginWebTest {

    private final String reporterFirstName = Faker.instance().name().firstName();
    private final String reporterLastName = Faker.instance().name().lastName();
    public String referenceType;
    public String localReceiptDate = "01-DEC-2022";
    public String patientFirstName = "Mia";
    public String patientLastName = "Johns";
    public String patientInitials = "LJ";
    public String patientDateOfBirth = "25-JAN-2003";
    public String patientAgeAtOnset = "20";
    public String patientSubjectID = "PAT202407";
    public String protocolId = ProductEncodingTerms.WNDG007;
    public String referenceID = "ELEM-170604";
    List<String> gridColumnsDisplayed = List.of(DuplicateSearchResultColumns.CASE_CATEGORY.getValue());
    private IntakeComponentModel intakeModel;
    private CaseComponentModel caseModel;
    private DuplicateSearchScreenDto duplicateSearchScreenDto;
    private RefMedDraSynMappingModel refMedDraSynMappingModel;
    private ReportersComponentModel intakeReportersComponentModel;
    private ReportersComponentModel caseReportersComponentModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_170604_VerifyCaseCategoryShouldAppearInSearchResultGrid() {

        referenceType = ReferenceTypeSnowflake.GP_MEDICAL_NUMBER.getLabelLocalized();
        refMedDraSynMappingModel = RefMedDraSynMappingSnowflake.SYN_20397.getEvent();

        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-170604-INTAKE01").getINTAKE_ID().get(0)))
                .build();

        caseModel = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-170604-CASE01").getCSR_NUMBER().get(0)))
                .build();

        duplicateSearchScreenDto = DuplicateSearchScreenDto.builder()
                .caseCategory(CLINICAL_TRIAL)
                .caseType(SOLICITED)
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .localReceiptDate(localReceiptDate)

                .referenceType(referenceType)
                .referenceID(referenceID)

                .eventAsReported(FEVER)
                .pt(refMedDraSynMappingModel.getJsonDataPtNameLocalized())

                .patientFirstName(patientFirstName)
                .patientLastName(patientLastName)
                .patientInitials(patientInitials)
                .patientDateOfBirth(patientDateOfBirth)
                .patientAgeAtOnset(patientAgeAtOnset)
                .patientAgeAtOnsetUnit(AgeUnit.YEARS.getText())
                .patientGender(Gender.FEMALE.getText())
                .patientSubjectID(patientSubjectID)

                .studyProtocolID(protocolId)

                .reporterFirstName(reporterFirstName)
                .reporterLastName(reporterLastName)
                .country(CountrySnowflake.AL.getLabelLocalized())

                .build();
    }

    @TmsLinks({@TmsLink("ELEM-170604")})
    @Description("Full IVP - True | Duplicate Search | iSearch | Verify Case Category should appear in search result grid")
    @Test(groups = {"ELEM-170604", "Formal", "Regression", "V9", "Chromium", "English"})
    public void ELEM_170604_VerifyCaseCategoryShouldAppearInSearchResultGrid() {

        intakeReportersComponentModel = ReportersComponentModel.builder()
                .id(APIPageFactory.getCSRReporterQuery().getPrimaryReporterIdByCaseNumber(String.valueOf(TestData.csvMap.get("ELEM-170604-INTAKE01").getCASE_NUMBER().get(0))))
                .firstName(reporterFirstName)
                .lastName(reporterLastName)
                .build();
        caseReportersComponentModel = ReportersComponentModel.builder()
                .id(APIPageFactory.getCSRReporterQuery().getPrimaryReporterIdByCaseNumber(String.valueOf(TestData.csvMap.get("ELEM-170604-CASE01").getCASE_NUMBER().get(0))))
                .firstName(reporterFirstName)
                .lastName(reporterLastName)
                .build();

        add(new UpdateReporter(intakeReportersComponentModel)).trigger();
        add(new UpdateReporter(caseReportersComponentModel)).trigger();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new VerifyDuplicateSearchFieldsFeature(duplicateSearchScreenDto)).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyCaseNumberPresentInSearchResultsFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyDuplicateSearchResultGridHaveColumns(gridColumnsDisplayed)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(
                DuplicateSearchResultsDto.builder()
                        .caseNumber(caseModel.getCaseNumber())
                        .caseCategory(CLINICAL_TRIAL)
                        .build())).trigger();
        add(new VerifyColumnDisplayedAfterColumnOnDuplicateSearchGridFeature(LOCAL_RECEIPT_DATE, CASE_CATEGORY)).trigger();
    }
}