package domain.web.featuresimpl.japan.caseintake.inboxitem;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.UserType;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.InboxRecordBaseFeature;
import domain.web.pageobjects.components.caseintake.IRecordPageHeader;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IAckPrintPreviewTab;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.InboxItemRecordPage;
import helpers.SOQLHelpers;
import data.models.caseintake.InboxComponentModel;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyAckAllFormPreviewFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IInboxItemRecordPage page;
    IAckPrintPreviewTab previewTab;
    IGlobalHeader globalHeader;
    private String ackStatus;
    private String e2bType;
    private List<String> expectedAcknowledgementData;
    private UserType userType = UserType.ADMIN;

    public VerifyAckAllFormPreviewFeature(InboxComponentModel model, String ackStatus, String e2bType) {
        this.model = model;
        this.ackStatus = ackStatus;
        this.e2bType = e2bType;
        this.globalHeader = new GlobalHeader();
    }
    public VerifyAckAllFormPreviewFeature(InboxComponentModel model, String ackStatus, String e2bType, UserType userType) {
        this.model = model;
        this.ackStatus = ackStatus;
        this.e2bType = e2bType;
        this.globalHeader = new GlobalHeader();
        this.userType = userType;
    }
    public VerifyAckAllFormPreviewFeature(InboxComponentModel model, String ackStatus, List<String> expectedAcknowledgementData) {
        this.model = model;
        this.ackStatus = ackStatus;
        this.globalHeader = new GlobalHeader();
        this.expectedAcknowledgementData = expectedAcknowledgementData;
    }

    public VerifyAckAllFormPreviewFeature(InboxComponentModel model, String ackStatus, List<String> expectedAcknowledgementData, UserType userType) {
        this.model = model;
        this.ackStatus = ackStatus;
        this.globalHeader = new GlobalHeader();
        this.expectedAcknowledgementData = expectedAcknowledgementData;
        this.userType = userType;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
        waitForHTML(Duration.ofSeconds(120));

        previewTab = CaseIntakePageFactory.getAckPrintPreviewTab();
    }

    @Override
    public void execute() {
        IRecordPageHeader<InboxItemRecordPage> pageHeader = page.recordPageHeader();
        pageHeader.verifyACKStatusDisplayed(ackStatus);

        String decodedAckFileId = SOQLHelpers.getDecodedAckFileIdByInboxId(model.getId(), userType);
        Assert.assertNotNull(decodedAckFileId, "Ack file id is null");
        Selenide.sleep(5000);

        pageHeader.verifyACKStatus(ackStatus).verifyACKImage(ackStatus).clickACKStatus();
        page.getBoxPreviewerComponent().verifyBoxPreviewerComponentDisplayed(true);

        if (expectedAcknowledgementData != null && !expectedAcknowledgementData.isEmpty()) {
            page.getBoxPreviewerComponent().verifyE2BAllData(expectedAcknowledgementData);
        }
        page.getBoxPreviewerComponent().downloadPDF();
    }
}