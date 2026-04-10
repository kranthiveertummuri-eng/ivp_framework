package web.caseintake.intakeitems.ELEM_150653;

import data.enums.AppUser;
import data.enums.caseintake.DuplicateSearchResultColumns;
import data.enums.caseintake.UserType;
import data.models.caseintake.*;
import data.picklists.CaseTypeSnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.picklists.CountrySnowflake.US;

public class VerifyColumnHeadersOnDuplicateSearchTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-139486")})
    @Description("Dup search | Full IVP | i search | Verify the presence of New Column Name into dupsearch result grid")
    @Test(groups = {"ELEM-139486", "SanityV8", "Regression", "Formal"})
    public void verifyColumnHeadersOnDuplicateSearchTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem(UserType.US_SUPERVISOR_USER);
        add(new FillCaseOverviewComponentFeature(intakeItemModel, getCountryModel()))
                .add(new LaunchDuplicateSearch())
                .add(new ClickOnSimpleSearchCheckboxAndClearAllButton())
                .add(new VerifyThatDuplicateSearchScreenAllFieldsAreBlank())
                .add(new FillCaseOverviewInfoOnDuplicateSearchFeature(caseOverviewModel()))
                .add(new PerformSearchOnDuplicateSearchPageFeature())
                .add(new VerifyCCScreenTableColumnsFeature(getColumns()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
    }
    private CaseComponentModel getCountryModel() {
        return CaseComponentModel.builder()
                .countryOfIncidence(US)
                .build();
    }
    private CaseComponentModel caseOverviewModel(){
        return CaseComponentModel.builder()
                .caseType(CaseTypeSnowflake.SOLICITED)
                .build();
    }
    private List<String> getColumns() {
        return List.of(DuplicateSearchResultColumns.CASE_NUMBER.getValue(),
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
    }
}