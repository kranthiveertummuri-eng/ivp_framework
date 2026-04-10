package web.caseintake.intakeitems.ELEM_77227;

import data.enums.caseintake.CaseErrors;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.DateHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.dto.CaseErrorWarningDto;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import java.util.List;

public class VerifyInitialFollowUpCRDAndMRDRulesTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-78232")})
    @Description("Intake item created manually -> MRD and CRD less than Start date from the Event record " +
            "-> MRD and CRD from Initial/Follow-up section and Start Date from Event section " +
            "are highlighted and have warning message")
    @Test(enabled = false)
    public void verifyStartDateRulesFromEventForCreatedManuallyIntakeTest() {
        add(new CreateIntakeManuallyFeature(getCaseModel())).trigger();
        InboxComponentModel intake = getUpdatedIntakeModel();

        add(new FillEventsComponentFeature(intake, getEventModel()))
                .add(new VerifyEventDVCFeature(intake, getEventMRDErrorModel(), true))
                .add(new VerifyEventDVCFeature(intake, getEventCRDErrorModel(), true))
                .add(new VerifyInitialFollowUpDVCFeature(intake, getInitialFollowUpErrorModel(), true))
                .add(new VerifyCaseErrorComponentValidationRulesFeature(intake, getErrorList(), true))
                .triggerWithoutLogin();
    }

    private InitialFollowUpComponentModel getCaseModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastDate())
                .build();
    }

    private EventComponentModel getEventModel() {
        return EventComponentModel.builder()
                .startDate(DateHelper.getCurrentDateFormatDMY())
                .build();
    }

    private EventComponentModel getUpdatedEventModel() {
        return EventComponentModel.builder()
                .startDate(DateHelper.get2DaysPastDateFormatDMY())
                .build();
    }

    private EventComponentModel getEventMRDErrorModel() {
        return EventComponentModel.builder()
                .startDate(CaseErrors.MRD_LESS_THAN_EVENT_START_DATE.getName())
                .build();
    }

    private InitialFollowUpComponentModel getInitialFollowUpErrorModel() {
        return InitialFollowUpComponentModel.builder()
                .manufacturerReceiptDate(CaseErrors.MRD_LESS_THAN_EVENT_START_DATE.getName())
                .centralReceiptDate(CaseErrors.CRD_LESS_THAN_EVENT_START_DATE.getName())
                .build();
    }


    private EventComponentModel getEventCRDErrorModel() {
        return EventComponentModel.builder()
                .startDate(CaseErrors.CRD_LESS_THAN_EVENT_START_DATE.getName())
                .build();
    }

    private CaseErrorWarningDto getCaseEventMRDModel() {
        return CaseErrorWarningDto.builder()
                .section("Case Event")
                .message(CaseErrors.MRD_LESS_THAN_EVENT_START_DATE.getName())
                .build();
    }

    private CaseErrorWarningDto getInitialMRDModel() {
        return CaseErrorWarningDto.builder()
                .section("Case Version")
                .message(CaseErrors.MRD_LESS_THAN_EVENT_START_DATE.getName())
                .build();
    }

    private CaseErrorWarningDto getInitialCRDModel() {
        return CaseErrorWarningDto.builder()
                .section("Case Version")
                .message(CaseErrors.CRD_LESS_THAN_EVENT_START_DATE.getName())
                .build();
    }

    private CaseErrorWarningDto getCaseEventCRDModel() {
        return CaseErrorWarningDto.builder()
                .section("Case Event")
                .message(CaseErrors.CRD_LESS_THAN_EVENT_START_DATE.getName())
                .build();
    }

    private List<CaseErrorWarningDto> getErrorList() {
        return List.of(getCaseEventMRDModel(), getCaseEventCRDModel(), getInitialCRDModel(), getInitialMRDModel());
    }
}