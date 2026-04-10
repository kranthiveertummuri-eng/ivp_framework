package web.caseintake.intakeitems.ELEM_75006;

import data.dto.CaseErrorWarningDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.CaseErrors;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.DateHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class VerifyInitialCRDAndMRDRulesTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-76348"), @TmsLink("ELEM-76342")})
    @Description("Intake item -> MRD/CRD less then Start date from the Event record -> MRD from Initial/Follow-up section" +
            " and Start Date from Event section are highlighted with the Warning + 'Case Errors / Warnings'")
    @Test(enabled = false)
    public void verifyInitialCRDAndMRDRulesTest() {
        File inputfile = getUniqueE2bR2Form();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new FillEventsComponentFeature(inboxItemModel, getEventModel()))
                .add(new EditInitialFollowUpFeature(inboxItemModel, getInitialFollowUpModel()))
                .add(new DeleteEventFeature(inboxItemModel, true))
                .add(new VerifyEventDVCFeature(inboxItemModel, getEventMRDErrorModel(), true))
                .add(new VerifyEventDVCFeature(inboxItemModel, getEventCRDErrorModel(), true))
                .add(new VerifyInitialFollowUpDVCFeature(inboxItemModel, getInitialFollowUpErrorModel(), true))
                .add(new VerifyCaseErrorComponentValidationRulesFeature(inboxItemModel, getErrorList(), true))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
    }

    private InitialFollowUpComponentModel getInitialFollowUpModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastTwoDays())
                .centralReceiptDate(DateHelper.getPastTwoDays())
                .manufacturerReceiptDate(DateHelper.getPastTwoDays())
                .build();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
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