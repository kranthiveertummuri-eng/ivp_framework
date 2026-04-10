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

public class VerifyEventHospitalizationBlankDVCTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-66526")})
    @Description("Intake item -> Event record has 'Caused/Prolonged Hospitalization'= rue -> 'Event Hospitalizations' " +
            "record has 'Hosp.Duration'/'Hosp.Start Date'=blank -> 'Caused/Prolonged Hospitalization', 'Hosp.Duration'," +
            " 'Hosp.Start Date' highlighted with Warnings")
    @Test(enabled = false)
    public void verifyEventHospitalizationBlankDVCTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillEventsComponentFeature(intake, getEventModel()))
                .add(new OpenEventRelatedRecordFeature(intake))
                .add(new FillEventHospitalizationsFeature(intake, HospitalizationComponentModel.builder().build()))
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


    private HospitalizationComponentModel getEventHospitalizationErrorModel() {
        return HospitalizationComponentModel.builder()
                .startDate(CaseErrors.START_DATE_OR_DURATION_BLANK.getName())
                .duration(CaseErrors.START_DATE_OR_DURATION_BLANK.getName())
                .unit(CaseErrors.START_DATE_OR_DURATION_BLANK.getName())
                .build();
    }

    private EventComponentModel getEventStartDateErrorModel() {
        return EventComponentModel.builder()
                .causedProlongedHospitalizationBoolean(false)//CaseErrors.START_DATE_OR_DURATION_BLANK.getName()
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