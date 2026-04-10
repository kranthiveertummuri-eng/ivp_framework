package web.caseintake.intakeitems.ELEM_100089;

import com.codeborne.selenide.Selenide;
import data.dto.CaseCompareDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.UpdateCaseIntakeStatusFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.ItemStatus.MARKED_AS_DUPLICATE;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class MarkingR2FDAIntakeAsDuplicateTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel1;
    InboxComponentModel inboxItemModel2;
    @TmsLinks({@TmsLink("ELEM-103081")})
    @Description("E2B R2 | Single ICSR - Verify Negative ACK (NACK) generation when marking intake as Duplicate on FCCM screen (Full IVP)")
    @Test(groups= {"Regression", "R2", "NACK"})
    public void markingR2FDAIntakeAsDuplicateTest() {
        File inputfile1 = getUniqueE2bR2Form();
        inboxItemModel1 = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile1);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel1, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel1, getSDModel()))
                .add(new AcceptAllGroupsFeature(inboxItemModel1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel1, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(inboxItemModel1))
                .trigger();
        InboxComponentModel intake = getUpdatedIntakeModel();
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId());
        File inputfile2 = getUniqueE2bR2Form();
        inboxItemModel2 = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile2);
        Selenide.sleep(20000);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel2, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel2, getSDModel()))
                .add(new AcceptAllGroupsFeature(inboxItemModel2))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel2, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new UpdateCaseIntakeStatusFeature(inboxItemModel2, caseModel.getCaseNumber(), getCaseCompareModel()))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel2, ACKStatus.NEGATIVE_ACK.getName()))
                .triggerWithoutLogin();
        // TODO Update ACK data verification
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
    private CaseCompareDto getCaseCompareModel(){
        return CaseCompareDto.builder()
                .relationship("Duplicate")
                .justification("Incoming case data is duplicate to existing case data")
                .intakeStatus(MARKED_AS_DUPLICATE)
                .build();
    }
}
