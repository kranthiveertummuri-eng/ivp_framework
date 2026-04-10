package web.caseintake.inboxitems;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.SDGridInput;
import data.enums.caseintake.StorageFileName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.SDGridToggle.ADD_TO_ALL_GROUPS;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class SendDocumentForProcessingTest extends CIBaseWebTest {
    InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-5795"), @TmsLink("ELEM-27863"), @TmsLink("ELEM-12753")})
    @Description("Several Source Document records selected and sent for the further processing")
    @Test(groups = {"Smoke"})
    public void sendDocumentForProcessingTest() {
        inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        SDDto sdDto = getSdModelByFileName(DUMMY_CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyInboxHeaderFeature(getExpectedModel()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto))
                .add(new SendDocumentForProcessingFeature(inbox, sdDto))
                .add(new VerifySDDetailsInboxFeature(inbox, getVerifiedSDModel()))
                .add(new VerifySDGridInputsEnabledFeature(inbox, getVerifiedSDModel(), getDisabledInputs(), false))
                .trigger();
    }

    private InboxComponentModel getExpectedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.IN_PROGRESS)
                .build().editOf(inbox);
    }

    private SDDto getVerifiedSDModel() {
        return SDDto.builder()
                .fileName(StorageFileName.DUMMY_CIOMS.getName())
                .documentStatus(DocumentExtractionStatusCIIB.IN_PROGRESS.getName())
                .build();
    }

    private List<SDGridInput> getDisabledInputs() {
        return List.of(ADD_TO_ALL_GROUPS);
    }

}