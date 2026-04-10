package web.caseintake.intakeitems.ELEM_100089;

import com.codeborne.selenide.Selenide;
import data.dto.CaseCompareDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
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
import java.util.List;

import static data.enums.caseintake.ItemStatus.MARKED_AS_DUPLICATE;
import static utils.E2bFormUtil.getUniqueE2bR3NewForm;

public class MarkingR3MultipleIcsrAsDuplicateTest extends CIBaseWebTest {

    InboxComponentModel inboxItemModel;
    List<InboxComponentModel> intakeList;

    @TmsLinks({@TmsLink("ELEM-104636")})
    @Description("E2B R3 | Multiple ICSR - Verify Negative ACK (NACK) generation when marking third intake as 'Duplicate'on FCCM (CI) Screen (Full IVP)")
    @Test(groups= {"Regression"})
    public void markingR3MultipleIcsrAsDuplicateTest() {
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.R3_EMA_MULTIPLE_ICSR);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        UserType userType = UserType.EU_STANDARD_USER;
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        Selenide.sleep(10000);
        intakeList = SOQLHelpers.getIntakesByInboxId(inboxItemModel.getId(), userType);
        add(new ChangeOwnerFromIntakeRecordFeature(getInboxModel(0), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(getInboxModel(0)))
                .add(new ChangeOwnerFromIntakeRecordFeature(getInboxModel(1), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(getInboxModel(1)))
                .triggerWithoutLogin();
        Selenide.sleep(20000);
        InboxComponentModel intake = getUpdatedIntakeModel(userType);
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId(), UserType.CI_CP_EU_GLOBAL);
        add(new ChangeOwnerFromIntakeRecordFeature(getInboxModel(2), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new UpdateCaseIntakeStatusFeature(getInboxModel(2), caseModel.getCaseNumber(), getCaseCompareModel()))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.NEGATIVE_ACK.getName()))
                .triggerWithoutLogin();

        // TODO Update ACK data verification
    }

    private InboxComponentModel getInboxModel(int index) {
        return InboxComponentModel.builder()
                .id(intakeList.get(index).getId())
                .intakeItem(intakeList.get(index).getIntakeItem())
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
