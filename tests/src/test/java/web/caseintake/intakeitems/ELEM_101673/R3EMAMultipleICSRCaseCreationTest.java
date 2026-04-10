package web.caseintake.intakeitems.ELEM_101673;

import com.codeborne.selenide.Selenide;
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
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static utils.E2bFormUtil.getUniqueE2bR3NewForm;

public class R3EMAMultipleICSRCaseCreationTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;
    List<InboxComponentModel> intakeList;
    @TmsLinks({@TmsLink("ELEM-105432")})
    @Description("E2B R3 | Multiple ICSR - Verify Positive ACK generation when case is created for all intakes (Full IVP)")
    @Test(groups= {"Regression", "Formal", "Sanity"})
    public void r3EMAMultipleICSRCaseCreationTest() {
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.R3_MULTIPLE_ICSR);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        Selenide.sleep(10000);
        intakeList = SOQLHelpers.getIntakesByInboxId(inboxItemModel.getId(), UserType.EU_STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(getInboxModel(0), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(getInboxModel(0)))
                .add(new ChangeOwnerFromIntakeRecordFeature(getInboxModel(1), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(getInboxModel(1)))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName()))
                .triggerWithoutLogin();

        //TODO Update ACK data validation
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
    private InboxComponentModel getInboxModel(int index) {
        return InboxComponentModel.builder()
                .id(intakeList.get(index).getId())
                .intakeItem(intakeList.get(index).getIntakeItem())
                .build();
    }
}
