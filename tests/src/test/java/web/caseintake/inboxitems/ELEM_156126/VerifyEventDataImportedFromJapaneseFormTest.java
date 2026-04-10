package web.caseintake.inboxitems.ELEM_156126;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.picklists.EventOutcomeSnowflake;
import data.picklists.EventSeriousnessSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyEventAllFieldsFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import org.testng.annotations.Test;
import utils.FileUtil;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.SourceGroup.GROUP1;

public class VerifyEventDataImportedFromJapaneseFormTest extends CIBaseWebTest {


    @TmsLinks({@TmsLink("ELEM-119303")})
    @Test(description = "Japan Form (Reaction - Adverse Events) | Verify that form is getting processed and data is imported in intake sections successfully",
            groups = {"ELEM-119303", "SanityV7", "Regression", "Japan"})
    public void verifyEmailJapaneseFormProcessingTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlowJP(StorageFileName.CIOMS_JP);
        SDDto sdDto = FileUtil.getSdModelByFileName(StorageFileName.CIOMS_JP.getName());

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName()))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.JP_USER))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        inbox = SOQLHelpers.getIntakeFromInboxId(inbox, UserType.JP_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName()))
                .add(new VerifyEventAllFieldsFeature(getEvents()))
                .triggerWithoutLogin();
    }

    private List<EventComponentModel> getEvents() {
        EventComponentModel eventFirst = EventComponentModel.builder()
                .eventAsReportedJa("嘔吐")
                .eventSeriousness(EventSeriousnessSnowflake.NON_SERIOUS)
                .startDate("2021-09-20 00:00")
                .endDate("2021-09-30 00:00")
                .outcome(EventOutcomeSnowflake.RECOVERED_RESOLVED)
                .build();
        EventComponentModel eventSecond = EventComponentModel.builder()
                .eventAsReportedJa("頭痛")
                .eventSeriousness(EventSeriousnessSnowflake.MEDICALLY_SIGNIFICANT)
                .outcome(EventOutcomeSnowflake.UNKNOWN)
                .startDate("2021-09-20 00:00")
                .build();
        EventComponentModel eventThird = EventComponentModel.builder()
                .eventAsReportedJa("発疹")
                .eventSeriousness(EventSeriousnessSnowflake.RESULTS_IN_DEATH)
                .outcome(EventOutcomeSnowflake.NOT_RECOVERED_NOT_RESOLVED_ONGOING)
                .startDate("2021-09-30 00:00")
                .build();
        EventComponentModel eventFourth = EventComponentModel.builder()
                .eventAsReportedJa("発熱")
                .eventSeriousness(EventSeriousnessSnowflake.LIFE_THREATENING)
                .outcome(EventOutcomeSnowflake.RECOVERED_RESOLVED)
                .startDate("2021-09-30 00:00")
                .endDate("2021-09-30 00:00")
                .build();
        return List.of(eventFirst, eventSecond, eventThird, eventFourth);
    }
}
