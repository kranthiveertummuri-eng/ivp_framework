package web.Chromium.Intake.duplicate_search.ELEM_156301;

import data.dto.DuplicateSearchScreenDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.AgeUnit;
import data.picklists.CountrySnowflake;
import data.picklists.Gender;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import db.models.RefMedDraSynMappingModel;
import db.objects.RefMedDraSynMappingSnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import static data.constans.UIStrings.*;
import static data.enums.caseintake.EventEncodingTerms.FEVER;

public class ELEM_156301_CI extends NoLoginWebTest {

    private CaseComponentModel caseModel;
    private IntakeComponentModel intakeModel;
    private DuplicateSearchScreenDto duplicateSearchScreenDto;
    private DuplicateSearchScreenDto duplicateSearchScreenDtoFieldLabels;
    private RefMedDraSynMappingModel refMedDraSynMappingModel;
    public String localReceiptDate = "01-DEC-2022";
    public String patientFirstName = "Jessica";
    public String patientLastName = "Alba";
    public String patientInitials = "JM";
    public String patientDateOfBirth = "11-JAN-2004";
    public String patientAgeAtOnset = "22";
    public String patientSubjectID = "PAT2024-112";
    public String pt = "Rash";
    public String eventStartDate = "31-JAN-2019";
    public String protocolId = "WNDG002";
    public String reporterFirstName = "Jina";
    public String reporterLastName = "Mannon";
    public String productName = "IVP Test Product2 - %";
    public String genericName = "IVP Generic with % (percent)";
    public String referenceType = "Companion Case";
    public String referenceID = "REF-01";

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_156301() {
        refMedDraSynMappingModel = RefMedDraSynMappingSnowflake.SYN_75675.getEvent();

        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-156301-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-156301-CASE01").getCSR_NUMBER().get(0)))
                .build();

        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-156301-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-156301-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        duplicateSearchScreenDto = DuplicateSearchScreenDto.builder()
                .caseCategory(SPONTANEOUS_NAMED_PATIENT_USE)
                .caseType(UNSOLICITED)
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .localReceiptDate(localReceiptDate)
                .workflowStatus("")

                .patientFirstName(patientFirstName)
                .patientLastName(patientLastName)
                .patientInitials(patientInitials)
                .patientDateOfBirth(patientDateOfBirth)
                .patientAgeAtOnset(patientAgeAtOnset)
                .patientAgeAtOnsetUnit(AgeUnit.YEARS.getText())
                .patientGender(Gender.FEMALE.getText())
                .patientSubjectID(patientSubjectID)

                .eventAsReported(FEVER)
                .pt(refMedDraSynMappingModel.getSynonymDescription())
                .eventStartDate(eventStartDate)

                .studyProtocolID(protocolId)

                .reporterFirstName(reporterFirstName)
                .reporterLastName(reporterLastName)
                .country(CountrySnowflake.US.getLabelLocalized())

                .productName(productName)
                .genericName(genericName)

                .referenceType(referenceType)
                .referenceID(referenceID)

                .build();

        duplicateSearchScreenDtoFieldLabels = DuplicateSearchScreenDto.builder()
                .organizationInstitution(UiSheetLabelsFromSnowflake_M_Z.ORGANIZATION_INSTITUTION__REPORTER__NA.getLocalizedLabel())
                .institutionID(UiSheetLabelsFromSnowflake_D_L.INSTITUTION_ID__REPORTER__NA.getLocalizedLabel())

                .author(UiSheetLabelsFromSnowflake_A_C.AUTHOR__CASE_OVERVIEW__LITERATURE.getLocalizedLabel())
                .title(UiSheetLabelsFromSnowflake_M_Z.TITLE__CASE_OVERVIEW__LITERATURE.getLocalizedLabel())
                .journal(UiSheetLabelsFromSnowflake_D_L.JOURNAL__CASE_OVERVIEW__LITERATURE.getLocalizedLabel())
                .year(UiSheetLabelsFromSnowflake_M_Z.YEAR__CASE_OVERVIEW__LITERATURE.getLocalizedLabel())
                .volume(UiSheetLabelsFromSnowflake_M_Z.VOLUME__CASE_OVERVIEW__LITERATURE.getLocalizedLabel())
                .digitalObjectIdentifier(UiSheetLabelsFromSnowflake_D_L.DIGITAL_OBJECT_IDENTIFIER__CASE_OVERVIEW__LITERATURE.getLocalizedLabel())
                .pages(UiSheetLabelsFromSnowflake_M_Z.PAGES__CASE_OVERVIEW__LITERATURE.getLocalizedLabel())

                .caseNumber(UiSheetLabelsFromSnowflake_A_C.CASE_NUMBER__CASE_OVERVIEW__NA.getLocalizedLabel())

                .build();
    }

    @TmsLinks({@TmsLink("ELEM-156301")})
    @Description("[U] Dup search | i-Search | PM algo | Verify the presence of relevant fields on duplicate search criteria page While un-check on 'Simple Search' checkbox")
    @Test(groups = {"ELEM-156301", "Smoke", "V8", "English", "Duplicate Search"})
    public void ELEM_156301_CI() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new VerifyDuplicateSearchFieldsFeature(duplicateSearchScreenDto)).trigger();
        add(new VerifyDuplicateSearchFieldsNotDisplayedFeature(duplicateSearchScreenDtoFieldLabels)).trigger();
        add(new VerifyDuplicateSearchCheckboxesFeature()).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(caseModel.getCaseNumber())).trigger();
    }
}