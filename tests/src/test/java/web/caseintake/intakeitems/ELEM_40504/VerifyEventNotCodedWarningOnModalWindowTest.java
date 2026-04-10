package web.caseintake.intakeitems.ELEM_40504;

import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillEventsComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyModalWindowWarningFromIntakeFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.EventEncodingTerms.FEVER;
import static data.picklists.CaseCategorySnowflake.SOLICITED_LITERATURE;
import static data.picklists.CountrySnowflake.US;
import static data.enums.caseintake.ProductEncodingTerms.TEST;

public class VerifyEventNotCodedWarningOnModalWindowTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink(value = "ELEM-43585"), @TmsLink(value = "ELEM-41585"), @TmsLink(value = "ELEM-41685")})
    @Description("User tries to create new case from Intake record where at least 'Event - MedDRA LLT' " +
            "OR 'Event - MedDRA PT' field is blank in Events section -> modal window with warning shall be displayed")

    @Test
    public void verifyEventNotCodedWarningOnModalWindowTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillCaseOverviewComponentFeature(intakeItemModel, getModel()))
                .add(new FillEventsComponentFeature(intakeItemModel, getInitialEventModel()))
                .add(new VerifyModalWindowWarningFromIntakeFeature(intakeItemModel, "Event Event is not coded."))
                .add(new FillEventsComponentFeature(intakeItemModel, getCodedEventModel()))
                .add(new VerifyModalWindowWarningFromIntakeFeature(intakeItemModel, "Event Event is not coded."))
                .trigger();
    }

    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .caseCategory(SOLICITED_LITERATURE)
                .isOverrideSeriousnessChecked(true)
                .isMedicallySignificant(true)
                .countryOfIncidence(US)
                .build();
    }

    private EventComponentModel getInitialEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(TEST)
                .build();
    }

    private EventComponentModel getCodedEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(FEVER)
                .build();
    }

}