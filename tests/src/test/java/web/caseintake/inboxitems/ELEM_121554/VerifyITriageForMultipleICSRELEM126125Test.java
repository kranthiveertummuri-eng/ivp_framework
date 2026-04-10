package web.caseintake.inboxitems.ELEM_121554;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SourceGroup;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxHeaderFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySourceDocumentPresentInGridFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static utils.E2bFormUtil.getUniqueE2bEuTriageForm;

public class VerifyITriageForMultipleICSRELEM126125Test extends NoLoginWebTest {

    private InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-126125")})
    @Description("iTriage | Multiple ICSR | All ICSR = \"Triage Rejected\" | Inbox = \"Triage Rejected\" | E2E")
    @Test(groups = {"ELEM-126125", "Regression", "Formal", "ITriage", "SanityV7"})
    public void verifyITriageForMultipleICSRELEM126125Test() {
        File file = getUniqueE2bEuTriageForm("R3-ELEM-126125.xml");
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, true))
                .add(new VerifyInboxHeaderFeature(triageInProgressModel(), ItemsCategory.TRIAGE))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifySourceDocumentPresentInGridFeature(triageRejectedSDModel1()))
                .add(new VerifySourceDocumentPresentInGridFeature(triageRejectedSDModel2()))
                .add(new VerifyInboxHeaderFeature(triageRejectedModel(), ItemsCategory.GENERAL))
                .add(new VerifySourceGroupFeature(SourceGroup.GROUP1, false))
                .add(new VerifySourceGroupFeature(SourceGroup.GROUP2, false))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, true))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.GENERAL, false))
                .trigger();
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

    private SDDto triageRejectedSDModel1() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Rejected")
                .build();
    }

    private SDDto triageRejectedSDModel2() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_002.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Rejected")
                .build();
    }
}
