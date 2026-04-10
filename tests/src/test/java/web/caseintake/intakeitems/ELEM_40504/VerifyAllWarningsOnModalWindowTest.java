package web.caseintake.intakeitems.ELEM_40504;

import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyModalWindowWarningFromDuplicateSearchScreenFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CaseCategorySnowflake.SOLICITED_LITERATURE;
import static data.picklists.CountrySnowflake.US;

public class VerifyAllWarningsOnModalWindowTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink(value = "ELEM-41586"), @TmsLink(value = "ELEM-41678"), @TmsLink(value = "ELEM-41597"),
            @TmsLink(value = "ELEM-43746")})
    @Description("User tries to create new case from Intake record where necessary data missing in Events, Products, Study" +
            " sections and 'Seriousness Criteria' checkbox is unchecked-> modal window with warning shall be displayed")
    @Test
    public void verifyAllWarningsOnModalWindowTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
                .add(new VerifyModalWindowWarningFromDuplicateSearchScreenFeature(intakeItemModel, getWarnings()))
                .trigger();
    }

    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .caseCategory(SOLICITED_LITERATURE)
                .countryOfIncidence(US)
                .build();
    }

    private String[] getWarnings() {
        return new String[]{"Case Overview Please select seriousness criteria.",
                "Event Event as Reported",
                "Product The record is missing details.",
                "Study The record is missing details.",
                "Study \"Study\" is not encoded."};
    }
}