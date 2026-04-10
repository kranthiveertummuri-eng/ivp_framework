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

public class VerifyEventHospitalNameAsBlankDVCTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-66412"), @TmsLink("ELEM-66522")})
    @Description("Intake item -> Event record with 'Caused/Prolonged Hospitalization' = true -> " +
            "'Event Hospitalizations' record has 'Hospital Name' as blank -> 'Caused/Prolonged Hospitalization', " +
            "'Hospital Name' highlighted with the Warning + 'Case Errors / Warnings'")
    @Test(enabled = false)
    public void verifyEventHospitalNameAsBlankDVCTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillEventsComponentFeature(intake, getEventModel()))
                .add(new OpenEventRelatedRecordFeature(intake))
                .add(new FillEventHospitalizationsFeature(intake, getEventHospitalizationDurationModel()))
                .add(new VerifyEventHospitalizationsDVCFeature(intake, getEventHospitalizationErrorModel(), true))
                .add(new VerifyEventDVCFeature(intake, getEventHospitalNameErrorModel(), true))
                .add(new VerifyEventDVCFeature(intake, getEventStartDateErrorModel(), true))
                .add(new VerifyCaseErrorComponentValidationRulesFeature(intake, getErrorList(), true))
                .trigger();
    }

    private EventComponentModel getEventModel() {
        return EventComponentModel.builder()
                .causedProlongedHospitalizationBoolean(false)
                .build();
    }

    private HospitalizationComponentModel getEventHospitalizationDurationModel() {
        return HospitalizationComponentModel.builder()
                .build();
    }

    private HospitalizationComponentModel getEventHospitalizationErrorModel() {
        return HospitalizationComponentModel.builder()
                .hospitalName(CaseErrors.HOSPITAL_NAME_IS_BLANK.getName())
                .startDate(CaseErrors.START_DATE_OR_DURATION_BLANK.getName())
                .duration(CaseErrors.START_DATE_OR_DURATION_BLANK.getName())
                .unit(CaseErrors.START_DATE_OR_DURATION_BLANK.getName())
                .build();
    }

    private EventComponentModel getEventHospitalNameErrorModel() {
        return EventComponentModel.builder()
                .causedProlongedHospitalizationBoolean(false) //causedProlongedHospitalization(CaseErrors.HOSPITAL_NAME_IS_BLANK.getName())
                .build();
    }

    private EventComponentModel getEventStartDateErrorModel() {
        return EventComponentModel.builder()
                .causedProlongedHospitalizationBoolean(false) //CaseErrors.START_DATE_OR_DURATION_BLANK.getName()
                .build();
    }

    private CaseErrorWarningDto getCaseEventErrorModel() {
        return CaseErrorWarningDto.builder()
                .section("Case Event")
                .message(CaseErrors.HOSPITAL_NAME_IS_BLANK.getName())
                .build();
    }

    private CaseErrorWarningDto getEventHospitalizationModel() {
        return CaseErrorWarningDto.builder()
                .section("Event Hospitalization")
                .message(CaseErrors.HOSPITAL_NAME_IS_BLANK.getName())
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
        return List.of(getCaseEventErrorModel(), getEventHospitalizationModel(), getEventHospitalizationStartDateModel(), getCaseEventStartDateModel());
    }
}