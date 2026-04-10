package web.caseintake.inboxitems.ELEM_121552;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.TriageButtonAvailabilityFeature;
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

public class ITriageDataValidationTriageRejectedCheckTest extends CIBaseWebTest {

    private InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-124697")})
    @Description("CI | iTriage | Single ICSR | E2E | Triage Rejected -> Data Validation Check")
    @Test(groups = {"Regression", "Formal", "ITriage"})
    public void iTriageDataValidationTriageRejectedCheckTest() {
        File file = getUniqueE2bR3Form("R3-ELEM-124697.xml");
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new VerifyInboxHeaderFeature(triageInProgressModel(), ItemsCategory.TRIAGE))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifySourceDocumentPresentInGridFeature(inboxItemModel, rejectedModelByDVR()))
                .add(new VerifyInboxHeaderFeature(triageRejectedModel(), ItemsCategory.GENERAL))
                .add(new TriageButtonAvailabilityFeature(inboxItemModel, rejectedModelByDVR(), false, false))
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

    private InboxComponentModel triageRejectedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.TRIAGE_REJECTED)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.COMPLETE)
                .build().editOf(inboxItemModel);
    }

    private SDDto rejectedModelByDVR() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentStatus("Data Validation Failed")
                .triageStatus("Triage Rejected")
                .build();
    }

}
