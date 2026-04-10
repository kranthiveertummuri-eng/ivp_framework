package web.caseintake.intakeitems.ELEM_67103;

import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.dto.CaseErrorWarningDto;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.caseintake.CaseErrors.CASE_SERIOSNESS_CRITERIA;
import static data.enums.caseintake.CaseErrors.EVENT_SERIOSNESS_CRITERIA;

public class VerifyRemovingSeriosnessCriteriaFromEventTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-78397"), @TmsLink("ELEM-79528")})
    @Description("Intake item created manually -> Intake has the Event record without any seriousness criteria " +
            "-> Warning message 'Please select seriousness criteria' should not be displayed")
    @Test
    public void verifyRemovingSeriosnessCriteriaFromEventTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillEventsComponentFeature(intake, EventComponentModel.builder().build()))
                .add(new VerifyEventSeriosnessWarningFeature(intake, false))
                .add(new VerifyCaseSeriosnessWarningFeature(intake, false))
                .add(new VerifyCaseErrorComponentValidationRulesFeature(intake, List.of(getEventSeriosnessModel(), getCaseSeriosnessModel()), false))
                .add(new VerifyNonSeriousCheckboxFeature(intake, false))
                .trigger();
    }

    private CaseErrorWarningDto getEventSeriosnessModel() {
        return CaseErrorWarningDto.builder()
                .section("Case Event")
                .message(EVENT_SERIOSNESS_CRITERIA.getName())
                .build();
    }

    private CaseErrorWarningDto getCaseSeriosnessModel() {
        return CaseErrorWarningDto.builder()
                .section("Case")
                .message(CASE_SERIOSNESS_CRITERIA.getName())
                .build();
    }
}