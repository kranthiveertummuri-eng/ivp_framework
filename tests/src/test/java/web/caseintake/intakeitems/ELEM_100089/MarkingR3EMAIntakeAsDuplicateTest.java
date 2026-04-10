package web.caseintake.intakeitems.ELEM_100089;

import com.codeborne.selenide.Selenide;
import data.dto.CaseCompareDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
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
import static utils.E2bFormUtil.getUniqueE2bR3NewForm;

public class MarkingR3EMAIntakeAsDuplicateTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel1;
    InboxComponentModel inboxItemModel2;

    @TmsLinks({@TmsLink("ELEM-103306")})
    @Description("E2B R3 | Single ICSR - Verify Negative ACK (NACK) generation when marking intake as Duplicate on FCCM screen (Full IVP)")
    @Test(groups= {"Regression", "NACK", "R3", "NACK"})
    public void markingR3EMAIntakeAsDuplicateTest() {
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.E2B_R3);
        inboxItemModel1 = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        UserType userType = UserType.EU_STANDARD_USER;
        add(new ChangeOwnerFromRecordFeature(inboxItemModel1, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel1, getSDModel()))
                .add(new AcceptAllGroupsFeature(inboxItemModel1))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel1, userType);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();
        intake = getUpdatedIntakeModel(userType);
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId(), userType);
        inboxItemModel2 = InboxItemsHelper.InboxItem.createAs2R3EMAInboxItem();
        Selenide.sleep(20000);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel2, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel2, getSDModel()))
                .add(new AcceptAllGroupsFeature(inboxItemModel2))
                .triggerWithoutLogin();
        InboxComponentModel intake2 = SOQLHelpers.getIntakeFromInboxId(inboxItemModel2, userType);
        add(new ChangeOwnerFromIntakeRecordFeature(intake2, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new UpdateCaseIntakeStatusFeature(intake2, caseModel.getCaseNumber(), getCaseCompareModel()))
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
