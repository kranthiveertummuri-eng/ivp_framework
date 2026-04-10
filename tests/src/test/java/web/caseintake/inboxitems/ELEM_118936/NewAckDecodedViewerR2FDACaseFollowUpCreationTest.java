package web.caseintake.inboxitems.ELEM_118936;

import com.codeborne.selenide.Selenide;
import data.dto.CaseCompareDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import data.picklists.ACKStatus;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.UpdateCaseIntakeStatusFeature;
import domain.web.featuresimpl.caseprocessing.CaseMergeFeature;
import domain.web.featuresimpl.caseprocessing.ChangeOwnerFromCaseRecordFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import repository.e2b.Ichicsr;
import repository.user.ConsumerUserDataRepo;
import util.e2b.E2BXmlDeserializer;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static data.enums.caseintake.ItemStatus.PENDING_AS_FOLLOWUP;
import static data.enums.caseintake.StorageFileName.R2_FDA_MULTIPLE_ICSR;
import static utils.E2bFormUtil.getUniqueE2bR2NewForm;
import static utils.FileUtil.getFileByName;

public class NewAckDecodedViewerR2FDACaseFollowUpCreationTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;
    List<InboxComponentModel> getIntakeList;
    @TmsLinks({@TmsLink("ELEM-121207")})
    @Description("E2B New Ack Decoded Viewer | R2 FDA Multiple ICSR | Case Follow Up -> ACK")
    @Test(groups= {"ELEM-121207","Formal", "ACK", "R2"})
    public void newAckDecodedViewerR2FDACaseFollowUpCreationTest() {
        File inputFile = getUniqueE2bR2NewForm(R2_FDA_MULTIPLE_ICSR);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName((inboxItemModel.getFileName()).replace("_utf8", ""));
        Ichicsr obj = E2BXmlDeserializer.deserializeR2Xml(file);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger();
        Selenide.sleep(20000);
        getIntakeList = SOQLHelpers.getIntakesByInboxId(inboxItemModel.getId(), UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(getInboxModel(0), AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(getInboxModel(0)))
                .add(new ChangeOwnerFromIntakeRecordFeature(getInboxModel(1), AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(getInboxModel(1)))
                .triggerWithoutLogin();
        Selenide.sleep(20000);
        InboxComponentModel intake = getUpdatedIntakeModel(UserType.STANDARD_USER);
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId(), UserType.CI_CP_US_GLOBAL);
        add(new ChangeOwnerFromIntakeRecordFeature(getInboxModel(2), AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new UpdateCaseIntakeStatusFeature(getInboxModel(2), caseModel.getCaseNumber(), getCaseCompareModel()))
                .triggerWithoutLogin();
        UserModel userCP = new ConsumerUserDataRepo().getCPSupervisorUser();
        add(new ChangeOwnerFromCaseRecordFeature(caseModel, userCP.getUserFullName()))
                .add(new CaseMergeFeature(caseModel))
                .triggerCP(userCP);
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName(), expectedData(obj)))
                .triggerCI(AppUser.US_GLOBAL_INTAKE_USER_1);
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

    private List<Map<String, String>> expectedData(Ichicsr ichicsr) {
        List<Map<String, String>> expectedData = new ArrayList<>();
        Map<String, String> icsrMessageHeader = new HashMap<>();
        icsrMessageHeader.put("M.1.1", "ichicsrack");
        icsrMessageHeader.put("M.1.2", "1.1");
        icsrMessageHeader.put("M.1.3", "1.0");
        icsrMessageHeader.put("M.1.4", "#");
        icsrMessageHeader.put("M.1.5", ichicsr.getIchicsrmessageheader().getMessagereceiveridentifier());
        icsrMessageHeader.put("M.1.6", ichicsr.getIchicsrmessageheader().getMessagesenderidentifier());
        icsrMessageHeader.put("M.1.7a", "204");
        icsrMessageHeader.put("M.1.7b", "#");
        expectedData.add(icsrMessageHeader);

        Map<String, String> messageAcknowledgement = new HashMap<>();
        messageAcknowledgement.put("A.1.1", ichicsr.getIchicsrmessageheader().getMessagenumb());
        messageAcknowledgement.put("A.1.2", "#");
        messageAcknowledgement.put("A.1.3", ichicsr.getIchicsrmessageheader().getMessagesenderidentifier());
        messageAcknowledgement.put("A.1.4", ichicsr.getIchicsrmessageheader().getMessagereceiveridentifier());
        messageAcknowledgement.put("A.1.5a", "#");
        messageAcknowledgement.put("A.1.5b", "#");
        messageAcknowledgement.put("A.1.6", "All ICSR loaded into system");
        expectedData.add(messageAcknowledgement);

        Map<String, String> reportAcknowledgementFirst = new HashMap<>();
        reportAcknowledgementFirst.put("B.1.1", ichicsr.getSafetyReport().get(0).getSafetyreportid());
        reportAcknowledgementFirst.put("B.1.2", ichicsr.getSafetyReport().get(0).getSafetyreportversion());
        reportAcknowledgementFirst.put("B.1.5", ichicsr.getSafetyReport().get(0).getCompanynumb());
        reportAcknowledgementFirst.put("B.1.7a", "#");
        reportAcknowledgementFirst.put("B.1.7b", "#");
        reportAcknowledgementFirst.put("B.1.8", "All ICSR loaded into system");
        reportAcknowledgementFirst.put("B.1.9", "#");
        expectedData.add(reportAcknowledgementFirst);

        Map<String, String> reportAcknowledgementSecond = new HashMap<>();
        reportAcknowledgementSecond.put("B.1.1", ichicsr.getSafetyReport().get(1).getSafetyreportid());
        reportAcknowledgementSecond.put("B.1.2", ichicsr.getSafetyReport().get(1).getSafetyreportversion());
        reportAcknowledgementSecond.put("B.1.5", ichicsr.getSafetyReport().get(1).getCompanynumb());
        reportAcknowledgementSecond.put("B.1.7a", "#");
        reportAcknowledgementSecond.put("B.1.7b", "#");
        reportAcknowledgementSecond.put("B.1.8", "All ICSR loaded into system");
        reportAcknowledgementSecond.put("B.1.9", "#");
        expectedData.add(reportAcknowledgementSecond);

        return expectedData;
    }
}
