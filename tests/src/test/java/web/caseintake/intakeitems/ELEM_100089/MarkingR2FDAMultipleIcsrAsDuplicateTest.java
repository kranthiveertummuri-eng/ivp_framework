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
import java.util.List;

import static data.enums.caseintake.ItemStatus.MARKED_AS_DUPLICATE;
import static data.enums.caseintake.StorageFileName.R2_FDA_MULTIPLE_ICSR;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class MarkingR2FDAMultipleIcsrAsDuplicateTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;
    List<InboxComponentModel> intakeList;
    @TmsLinks({@TmsLink("ELEM-104596")})
    @Description("E2B R2 | Multiple ICSR - Verify Negative ACK (NACK) generation when marking third intake as 'Duplicate' on (CI) FCCM screen (Full IVP)")
    @Test(groups= {"Regression", "R2", "NACK"})
    public void markingR2FDAMultipleIcsrAsDuplicateTest() {
        File file = getUniqueE2bR2Form(R2_FDA_MULTIPLE_ICSR);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger();
        Selenide.sleep(10000);
        intakeList = SOQLHelpers.getIntakesByInboxId(inboxItemModel.getId());
        add(new ChangeOwnerFromIntakeRecordFeature(getIntakeModel(0), AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(getIntakeModel(0)))
                .add(new ChangeOwnerFromIntakeRecordFeature(getIntakeModel(1), AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(getIntakeModel(1)))
                .triggerWithoutLogin();
        Selenide.sleep(20000);
        InboxComponentModel intake = getUpdatedIntakeModel();
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId());
        add(new ChangeOwnerFromIntakeRecordFeature(getIntakeModel(2), AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new UpdateCaseIntakeStatusFeature(getIntakeModel(2), caseModel.getCaseNumber(), getCaseCompareModel()))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.NEGATIVE_ACK.getName()))
                .triggerWithoutLogin();

        // TODO Update ACK data verification
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
    private InboxComponentModel getIntakeModel(int index) {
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
