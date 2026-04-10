package web.caseintake.inboxitems.ELEM_121554;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxHeaderFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySourceDocumentPresentInGridFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static utils.E2bFormUtil.getUniqueE2bR3Form;

public class VerifyITriageForMultipleICSRELEM126132Test extends CIBaseWebTest {

    private InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-126132")})
    @Description("iTriage | Multiple ICSR | E2E | Product and Country = Triage Accept list | Extraction = Data Validation Failed | Inbox = 'Triage Rejected'")
    @Test(groups = {"Regression", "Formal", "ITriage"})
    public void verifyITriageForMultipleICSRELEM126132Test() {
        File file = getUniqueE2bR3Form("R3-ELEM-126132.xml");
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, true))
                .add(new VerifyInboxHeaderFeature(triageInProgressModel(), ItemsCategory.TRIAGE))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifyInboxHeaderFeature(rejectedModel(), ItemsCategory.GENERAL))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, rejectedModelByDVR1()))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, rejectedModelByDVR2()))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, rejectedModelByDVR3()))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.GENERAL, false))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
    }

    private InboxComponentModel triageInProgressModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.TRIAGE_INPROGRESS)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.IN_PROGRESS)
                .build().editOf(inboxItemModel);
    }

    private InboxComponentModel rejectedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.TRIAGE_REJECTED)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.COMPLETE)
                .build().editOf(inboxItemModel);
    }

    private SDDto rejectedModelByDVR1() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentStatus("Data Validation Failed")
                .triageStatus("Triage Rejected")
                .build();
    }

    private SDDto rejectedModelByDVR2() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_002.xml"))
                .documentStatus("Data Validation Failed")
                .triageStatus("Triage Rejected")
                .build();
    }

    private SDDto rejectedModelByDVR3() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_003.xml"))
                .documentStatus("Data Validation Failed")
                .triageStatus("Triage Rejected")
                .build();
    }


}
