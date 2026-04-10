package web.caseintake.intakeitems.ELEM_65126;

import data.enums.caseintake.CaseErrors;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.dto.CaseErrorWarningDto;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.HospitalizationComponentModel;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

public class VerifyEventHospitalizationWithPopulatedStartDateDVCTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-66523")})
    @Description("Intake item -> Event record with 'Caused/Prolonged Hospitalization' = true -> 'Event Hospitalizations'" +
            " record has 'Hosp. Duration' as blank -> 'Caused/Prolonged Hospitalization', 'Hosp. Duration' highlighted " +
            "with the Warning + 'Case Errors / Warnings'")
    @Test(enabled = false)
    public void verifyEventHospitalizationWithPopulatedTStartDateDVCTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillEventsComponentFeature(intake, getEventModel()))
                .add(new OpenEventRelatedRecordFeature(intake))
                .add(new FillEventHospitalizationsFeature(intake, getEventStartDateModel()))
                .add(new VerifyEventHospitalizationsDVCFeature(intake, getEventHospitalizationErrorModel(), true))
                .add(new VerifyEventDVCFeature(intake, getEventStartDateErrorModel(), true))
                .add(new VerifyCaseErrorComponentValidationRulesFeature(intake, getErrorList(), true))
                .trigger();
    }

    private EventComponentModel getEventModel() {
        return EventComponentModel.builder()
                .causedProlongedHospitalizationBoolean(false)
                .build();
    }

    private HospitalizationComponentModel getEventStartDateModel() {
        return HospitalizationComponentModel.builder()
                .build();
    }


    private HospitalizationComponentModel getEventHospitalizationErrorModel() {
        return HospitalizationComponentModel.builder()
                .startDate(CaseErrors.START_DATE_OR_DURATION_BLANK.getName())
                .duration(CaseErrors.START_DATE_OR_DURATION_BLANK.getName())
                .unit(CaseErrors.START_DATE_OR_DURATION_BLANK.getName())
                .build();
    }

    private EventComponentModel getEventStartDateErrorModel() {
        return EventComponentModel.builder()
                .causedProlongedHospitalizationBoolean(false) //CaseErrors.START_DATE_OR_DURATION_BLANK.getName()
                .build();
    }

    private CaseErrorWarningDto getEventHospitalizationStartDateModel() {
        return CaseErrorWarningDto.builder()
                .section("Event Hospitalization")
                .message(CaseErrors.START_DATE_OR_DURATION_BLANK.getName())
                .build();
    }

    private CaseErrorWarningDto getCaseEventStartDateModel() {
        return CaseErrorWarningDto.builder()
                .section("Case Event")
                .message(CaseErrors.START_DATE_OR_DURATION_BLANK.getName())
                .build();
    }

    private List<CaseErrorWarningDto> getErrorList() {
        return List.of(getEventHospitalizationStartDateModel(), getCaseEventStartDateModel());
    }
}