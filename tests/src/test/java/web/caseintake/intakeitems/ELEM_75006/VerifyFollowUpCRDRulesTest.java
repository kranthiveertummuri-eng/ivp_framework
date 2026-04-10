package web.caseintake.intakeitems.ELEM_75006;

import data.dto.CaseErrorWarningDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.CaseErrors;
import data.enums.caseintake.UserType;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.DateHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.E2bFormUtil.getUniqueE2bR3Form;

public class VerifyFollowUpCRDRulesTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-77108")})
    @Description("Intake item -> CRD less then Start date from the Event record " +
            "-> Initial/Follow Up dropdown is not Initial -> DVC rules for the CRD from Initial/Follow-up section and Start Date from the Event section are NOT fired")
    @Test(enabled = false)
    public void verifyFollowUpCRDRulesTest() {
        File file = getUniqueE2bR3Form();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        UserType userType= UserType.EU_STANDARD_USER;
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, userType);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new FillEventsComponentFeature(intake, getEventModel()))
                .add(new DeleteEventFeature(intake, true))
                .add(new EditInitialFollowUpFeature(intake, getInitialFollowUpModel()))
                .add(new VerifyEventDVCFeature(intake, getEventMRDErrorModel(), true))
                .add(new VerifyEventDVCFeature(intake, getEventCRDErrorModel(), false))
                .add(new VerifyInitialFollowUpDVCFeature(intake, getDisplayedErrorModel(), true))
                .add(new VerifyInitialFollowUpDVCFeature(intake, getHiddenErrorModel(), false))
                .add(new VerifyCaseErrorComponentValidationRulesFeature(intake, getDisplayedErrorList(), true))
                .add(new VerifyCaseErrorComponentValidationRulesFeature(intake, getHiddenErrorList(), false))
                .triggerWithoutLogin();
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

    private InitialFollowUpComponentModel getDisplayedErrorModel() {
        return InitialFollowUpComponentModel.builder()
                .manufacturerReceiptDate(CaseErrors.MRD_LESS_THAN_EVENT_START_DATE.getName())
                .build();
    }

    private InitialFollowUpComponentModel getHiddenErrorModel() {
        return InitialFollowUpComponentModel.builder()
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

    private List<CaseErrorWarningDto> getDisplayedErrorList() {
        return List.of(getCaseEventMRDModel(), getInitialMRDModel());
    }

    private List<CaseErrorWarningDto> getHiddenErrorList() {
        return List.of(getCaseEventCRDModel(), getInitialCRDModel());
    }
}