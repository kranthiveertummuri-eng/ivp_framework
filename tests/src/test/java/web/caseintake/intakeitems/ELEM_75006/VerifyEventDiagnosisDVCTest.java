package web.caseintake.intakeitems.ELEM_75006;

import data.enums.caseintake.CaseErrors;
import domain.web.featuresimpl.caseintake.intakeitems.EditEventsComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillEventsComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseErrorComponentValidationRulesFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyEventDVCFeature;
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

public class VerifyEventDiagnosisDVCTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-76350")})
    @Description("Intake item -> Event record exist with 'Diagnosis' value is 'Symptom'-> Diagnosis' field from " +
            "the Event section is highlighted with the Warning + 'Case Errors / Warnings'")
    @Test
    public void verifyEventDiagnosisDVCTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillEventsComponentFeature(intake, getEventModel()))
                .add(new VerifyEventDVCFeature(intake, getEventDiagnosisErrorModel(), true))
                .add(new VerifyCaseErrorComponentValidationRulesFeature(intake, getErrorList(), true))
                .add(new EditEventsComponentFeature(intake, getUpdatedEventModel()))
                .add(new VerifyEventDVCFeature(intake, getEventDiagnosisErrorModel(), false))
                .add(new VerifyCaseErrorComponentValidationRulesFeature(intake, getErrorList(), false))
                .trigger();
    }

    private EventComponentModel getEventModel() {
        return EventComponentModel.builder()
                .diagnosis("Symptom")
                .build();
    }

    private EventComponentModel getUpdatedEventModel() {
        return EventComponentModel.builder()
                .diagnosis("Diagnosis")
                .build();
    }

    private EventComponentModel getEventDiagnosisErrorModel() {
        return EventComponentModel.builder()
                .diagnosis(CaseErrors.EVENT_DIAGNOSIS.getName())
                .build();
    }

    private CaseErrorWarningDto getCaseEventDiagnosisModel() {
        return CaseErrorWarningDto.builder()
                .section("Case Event")
                .message(CaseErrors.EVENT_DIAGNOSIS.getName())
                .build();
    }

    private List<CaseErrorWarningDto> getErrorList() {
        return List.of(getCaseEventDiagnosisModel());
    }
}