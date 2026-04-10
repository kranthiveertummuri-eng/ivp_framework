package web.caseintake.inboxitems.ELEM_102150;

import com.codeborne.selenide.Selenide;
import data.dto.CaseCompareDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import data.picklists.ACKStatus;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillCaseOverviewComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.UpdateCaseIntakeStatusFeature;
import domain.web.featuresimpl.caseprocessing.CaseMergeFeature;
import domain.web.featuresimpl.caseprocessing.ChangeOwnerFromCaseRecordFeature;
import helpers.EnvironmentHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static data.enums.caseintake.ItemStatus.PENDING_AS_FOLLOWUP;
import static data.enums.caseintake.StorageFileName.R2_PLUS_MULTIPLE_ICSR;
import static data.picklists.CountrySnowflake.ES;
import static utils.E2bFormUtil.getUniqueE2bR2PlusNewForm;

public class E2BPartyIDForR2PlusCaseFollowUpCreationTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;
    List<InboxComponentModel> getIntakeList;
    @TmsLinks({@TmsLink("ELEM-110457")})
    @Description("E2B Party ID | R2 PLUS | Case Follow Up Creation")
    @Test(groups= {"Regression"})
    public void e2BPartyIDForR2PlusCaseFollowUpCreationTest() {
        File file = getUniqueE2bR2PlusNewForm(R2_PLUS_MULTIPLE_ICSR);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        Selenide.sleep(10000);
        getIntakeList = SOQLHelpers.getIntakesByInboxId(inboxItemModel.getId(), UserType.EU_STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(getInboxModel(0), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new FillCaseOverviewComponentFeature(getInboxModel(0), getCaseModel()))
                .add(new CreateNewCaseFromIntakeFeature(getInboxModel(0)))
                .triggerWithoutLogin();
        Selenide.sleep(20000);
        InboxComponentModel intake = getUpdatedIntakeModel(UserType.EU_STANDARD_USER);
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId(), UserType.CI_CP_EU_GLOBAL);
        add(new ChangeOwnerFromIntakeRecordFeature(getInboxModel(1), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new FillCaseOverviewComponentFeature(getInboxModel(1), getCaseModel()))
                .add(new UpdateCaseIntakeStatusFeature(getInboxModel(1), caseModel.getCaseNumber(), getCaseCompareModel()))
                .triggerWithoutLogin();
        UserModel userCP = new ConsumerUserDataRepo().getCICPEUUser();
        Selenide.sleep(20000);
        add(new ChangeOwnerFromCaseRecordFeature(caseModel, userCP.getUserFullName()))
                .add(new CaseMergeFeature(caseModel))
                .triggerCP(userCP);
        Selenide.sleep(20000);
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName(), new ArrayList<>(), UserType.EU_STANDARD_USER))
                .triggerCI(AppUser.CASE_INTAKE_EU_USER1);
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
    private InboxComponentModel getInboxModel(int index) {
        return InboxComponentModel.builder()
                .id(getIntakeList.get(index).getId())
                .intakeItem(getIntakeList.get(index).getIntakeItem())
                .build();
    }
    private CaseCompareDto getCaseCompareModel(){
        return CaseCompareDto.builder()
                .relationship("Suspected Follow Up")
                .justification("Incoming file is not related to existing case selected")
                .intakeStatus(PENDING_AS_FOLLOWUP)
                .build();
    }
    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .countryOfIncidence(ES)
                .build();
    }

    private Map<String, String> expectedData() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("ichicsrmessageheader.messagereceiveridentifier", EnvironmentHelper.ENV.getR2PlusNewSender());
        expectedData.put("ichicsrmessageheader.messagesenderidentifier", EnvironmentHelper.ENV.getR2PlusNewReceiver());
        expectedData.put("acknowledgment.messageacknowledgment.icsrmessagereceiveridentifier", EnvironmentHelper.ENV.getR2PlusNewReceiver());
        expectedData.put("acknowledgment.messageacknowledgment.icsrmessagesenderidentifier",  EnvironmentHelper.ENV.getR2PlusNewSender());
        return expectedData;
    }
}
