package web.caseintake.inboxitems.ELEM_102150;

import com.codeborne.selenide.Selenide;
import data.dto.CaseCompareDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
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
import static data.picklists.CountrySnowflake.ES;
import static utils.E2bFormUtil.getUniqueE2bR3NewForm;

public class E2BPartyIDForR3EMACaseFollowUpCreationTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;
    List<InboxComponentModel> getIntakeList;
    @TmsLinks({@TmsLink("ELEM-111123"), @TmsLink("ELEM-121442")})
    @Description("E2B Party ID | R3 EMA | Case Follow Up Creation")
    @Test(groups= {"Regression", "R3EMA", "FollowUp"})
    public void e2BPartyIDForR3EMACaseFollowUpCreationTest() {
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.R3_EMA_NEW_PARTY_ID_MULTIPLE_ICSR);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        Selenide.sleep(10000);
        getIntakeList = SOQLHelpers.getIntakesByInboxId(inboxItemModel.getId(), UserType.EU_STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(getInboxModel(0), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new FillCaseOverviewComponentFeature(getInboxModel(0), getCaseModel()))
                .add(new CreateNewCaseFromIntakeFeature(getInboxModel(0)))
                .add(new ChangeOwnerFromIntakeRecordFeature(getInboxModel(1), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new FillCaseOverviewComponentFeature(getInboxModel(1), getCaseModel()))
                .add(new CreateNewCaseFromIntakeFeature(getInboxModel(1)))
                .triggerWithoutLogin();
        Selenide.sleep(20000);
        InboxComponentModel intake = getUpdatedIntakeModel(UserType.EU_STANDARD_USER);
        String caseNumber = SOQLHelpers.getSafetyCaseIdByIntake(intake.getId(), UserType.EU_STANDARD_USER);
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByCaseNumber(caseNumber, UserType.CI_CP_EU_GLOBAL);
        add(new ChangeOwnerFromIntakeRecordFeature(getInboxModel(2), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new FillCaseOverviewComponentFeature(getInboxModel(2), getCaseModel()))
                .add(new UpdateCaseIntakeStatusFeature(getInboxModel(2), caseModel.getCaseNumber(), getCaseCompareModel()))
                .triggerWithoutLogin();
        UserModel userCP = new ConsumerUserDataRepo().getCICPEUUser();
        Selenide.sleep(20000);
        add(new ChangeOwnerFromCaseRecordFeature(caseModel, userCP.getUserFullName()))
                .add(new CaseMergeFeature(caseModel))
                .triggerCP(userCP);
        Selenide.sleep(20000);
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName(), new ArrayList<>(), UserType.EU_STANDARD_USER))
                .add(new VerifyAcknowledgementDataFeature(
                        inboxItemModel,
                        ACKStatus.POSITIVE_ACK.getName(),
                        "R3 EMA", expectedData(),
                        UserType.EU_STANDARD_USER))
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
        expectedData.put("receiver.device.id.extension", EnvironmentHelper.ENV.getR3EMANewSender());
        expectedData.put("sender.device.id.extension", EnvironmentHelper.ENV.getR3EMANewReceiver());
        expectedData.put("mCCIIN000002UV01.receiver.device.id.extension", EnvironmentHelper.ENV.getR3EMANewSender());
        expectedData.put("mCCIIN000002UV01.sender.device.id.extension",  EnvironmentHelper.ENV.getR3EMANewReceiver());
        return expectedData;
    }
}
