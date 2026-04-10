package web.caseintake.intakeitems.ELEM_40504;

import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillEventsComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyModalWindowWarningFromDuplicateSearchScreenFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.picklists.CaseCategorySnowflake.SPONTANEOUS;
import static data.picklists.CountrySnowflake.US;
import static data.enums.caseintake.EventEncodingTerms.FEVER;

public class VerifyProductMissingDetailsWarningOnModalWindowTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink(value = "ELEM-41652")})
    @Description("User tries to create new case from Intake record where 'Product Name as Reported' field " +
            "is blank in Products section -> modal window with warning shall be displayed")

    @Test
    public void verifyProductMissingDetailsWarningOnModalWindowTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
                .add(new FillEventsComponentFeature(intakeItemModel, getEventModel()))
                .add(new VerifyModalWindowWarningFromDuplicateSearchScreenFeature(intakeItemModel, "Product The record is missing details."))
                .trigger();
    }

    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .caseCategory(SPONTANEOUS)
                .isOverrideSeriousnessChecked(true)
                .isMedicallySignificant(true)
                .countryOfIncidence(US)
                .build();
    }

    private EventComponentModel getEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(FEVER)
                .build();
    }
}