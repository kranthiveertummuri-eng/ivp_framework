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

import static utils.E2bFormUtil.getUniqueE2bR3EUTriageFormWithUniqueProduct;

public class VerifyITriageForMultipleICSRELEM126123Test extends CIBaseWebTest {

    private InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-126123")})
    @Description("iTriage | Multiple ICSR | 1 ICSR = \"Triage Pending\" | Remaining ICSR = \"Triage Accepted\" | Inbox = \"Triage Pending\"")
    @Test(groups = {"Regression", "Formal", "ITriage"})
    public void verifyITriageForMultipleICSRELEM126123Test() {
        File file = getUniqueE2bR3EUTriageFormWithUniqueProduct(2, "R3_ELEM_126123.xml");
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, true))
                .add(new VerifyInboxHeaderFeature(triageInProgressModel(), ItemsCategory.TRIAGE))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifyInboxHeaderFeature(triagePendingModel(), ItemsCategory.TRIAGE))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, triageAcceptedSDModel1()))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, triageAcceptedSDModel2()))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, triagePendingSDModel()))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, true))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.GENERAL, false))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
    }

    private InboxComponentModel triageInProgressModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.TRIAGE_INPROGRESS)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.IN_PROGRESS)
                .build().editOf(inboxItemModel);
    }

    private InboxComponentModel triagePendingModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.TRIAGE_PENDING)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.COMPLETE)
                .build().editOf(inboxItemModel);
    }

    private SDDto triageAcceptedSDModel1() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Accepted")
                .build();
    }

    private SDDto triageAcceptedSDModel2() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_003.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Accepted")
                .build();
    }

    private SDDto triagePendingSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_002.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Pending")
                .build();
    }
}
