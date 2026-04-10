package web.Chromium.Intake.duplicate_search.ELEM_139480;

import data.dto.DuplicateSearchResultsDto;
import data.enums.AppUser;
import data.enums.caseintake.DuplicateSearchResultColumns;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.caseintake.duplicatesearch.VerifyCaseNumberPresentInSearchResultsFeature;
import domain.web.featuresimpl.caseintake.duplicatesearch.VerifyDuplicateSearchResultGridDoesntHaveColumn;
import domain.web.featuresimpl.caseintake.duplicatesearch.VerifyDuplicateSearchResultGridHaveColumns;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class VerifyNewColumnNameInDupSearchScreenGridForSimpleSearch extends NoLoginWebTest {

    private String intakeId;
    private CaseComponentModel caseComponentModel;
    private DuplicateSearchResultsDto duplicateSearchResultsDto01;

    List<String> gridColumnsDisplayed = List.of(DuplicateSearchResultColumns.CASE_NUMBER.getValue(),
            DuplicateSearchResultColumns.CASE_STATUS.getValue(),
            DuplicateSearchResultColumns.LOCAL_RECIEPT_DATE.getValue(),
            DuplicateSearchResultColumns.COUNTRY_OF_INCIDENCE.getValue(),
            DuplicateSearchResultColumns.BUSINESS_UNIT.getValue(),
            DuplicateSearchResultColumns.PRIMARY_EVENT.getValue(),
            DuplicateSearchResultColumns.PRIMARY_PRODUCT.getValue(),
            DuplicateSearchResultColumns.PRIMARY_REPORTER.getValue(),
            DuplicateSearchResultColumns.ORGANIZATION_INSTITUTE.getValue(),
            DuplicateSearchResultColumns.PATIENT_INITIALS.getValue(),
            DuplicateSearchResultColumns.PROJECT_ID_PATIENT_ID.getValue());

    List<String> gridColumnsNotDisplayed = List.of(
            DuplicateSearchResultColumns.PRIMARY_REPORTER_COUNTRY.getValue(),
            DuplicateSearchResultColumns.CASE_CATEGORY.getValue(),
            DuplicateSearchResultColumns.INSTITUTE_ID.getValue());

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_139480() {
        intakeId = String.valueOf(TestData.csvMap.get("ELEM-139480-INTAKE01").getINTAKE_ID().get(0));

        String caseNumber01 = String.valueOf(TestData.csvMap.get("ELEM-139480-CASE01").getCSR_NUMBER().get(0));
        caseComponentModel = CaseComponentModel.builder().caseNumber(caseNumber01).build();
        duplicateSearchResultsDto01 = DuplicateSearchResultsDto.builder()
                .caseNumber(caseNumber01)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-139480")})
    @Description("Dupsearch| Full IVP | Simple search | Verify the presence New Column Name into dupsearch screen")
    @Test(groups = {"ELEM-139480", "Smoke", "V8", "English", "Duplicate Search"})
    public void VerifyNewColumnNameInDupSearchScreenGridForSimpleSearch() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeId)).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new ClickOnSimpleSearchCheckboxAndClearAllButton()).trigger();
        add(new VerifyThatDuplicateSearchScreenAllFieldsAreBlank()).trigger();
        add(new FillCaseNumberOnDuplicateSearchFeature(caseComponentModel.getCaseNumber())).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyCaseNumberPresentInSearchResultsFeature(caseComponentModel.getCaseNumber())).trigger();
        add(new VerifyDuplicateSearchResultGridHaveColumns(gridColumnsDisplayed)).trigger();
        add(new VerifyDuplicateSearchResultGridDoesntHaveColumn(gridColumnsNotDisplayed)).trigger();
    }
}