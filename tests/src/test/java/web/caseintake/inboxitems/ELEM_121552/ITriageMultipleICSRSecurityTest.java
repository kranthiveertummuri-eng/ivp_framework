package web.caseintake.inboxitems.ELEM_121552;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInboxAndAssignToSelfFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.UpdateTriageStatusFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxReassignmentWarningFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.Logout_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static utils.E2bFormUtil.getUniqueE2bR3FormWithUniqueProduct;

public class ITriageMultipleICSRSecurityTest extends NoLoginWebTest {

    private InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-125214"), @TmsLink("ELEM-125213")})
    @Description("CI | iTriage | Multiple ICSR | Security")
    @Test(groups = {"ELEM-125214", "ELEM-125213", "Regression", "Formal", "ITriage", "Sanity", "SanityV7"})
    public void iTriageMultipleICSRSecurityTest() {
        File file = getUniqueE2bR3FormWithUniqueProduct(1, "R3-ELEM-125214.xml");
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new VerifyInboxReassignmentWarningFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName(), "Owner cannot be changed for Triage Inprogress Inbox status."))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.GENERAL, false))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, true))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new NavigateToInboxAndAssignToSelfFeature(inboxItemModel.getId()))
                .add(new UpdateTriageStatusFeature(inboxItemModel, pendingModel(), acceptedPendingModel(), true))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.GENERAL, true))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, false))
                .trigger();

        add(new Logout_Impl()).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.GENERAL, false))
                .add(new SearchForInboxFeature(inboxItemModel, ItemsCategory.TRIAGE, false))
                .trigger();
    }

    private SDDto pendingModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Pending")
                .build();
    }

    private SDDto acceptedPendingModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .fileName(StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentStatus("Extracted")
                .triageStatus("Triage Accepted")
                .build();
    }
}
