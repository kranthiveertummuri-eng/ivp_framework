package domain.web.featuresimpl.caseintake.inboxrecord;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.UserType;
import domain.web.FeatureContext;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.IRecordPageHeader;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.InboxItemRecordPage;
import helpers.SOQLHelpers;
import data.models.caseintake.InboxComponentModel;
import org.testng.Assert;

import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Map;

import static utils.JavaScriptFunction.waitForHTML;

public class ClickACKAndVerifyACKFormPreviewFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IInboxItemRecordPage page;
    IGlobalHeader globalHeader;
    private final String ackStatus;
    private List<Map<String, String>> expectedAcknowledgementData;
    private UserType userType = UserType.ADMIN;

    public ClickACKAndVerifyACKFormPreviewFeature(InboxComponentModel model, String ackStatus) {
        this.model = model;
        this.ackStatus = ackStatus;
        this.globalHeader = new GlobalHeader();
    }

    public ClickACKAndVerifyACKFormPreviewFeature(InboxComponentModel model, String ackStatus, UserType userType) {
        this.model = model;
        this.ackStatus = ackStatus;
        this.globalHeader = new GlobalHeader();
        this.userType = userType;
    }

    public ClickACKAndVerifyACKFormPreviewFeature(InboxComponentModel model, String ackStatus, List<Map<String, String>> expectedAcknowledgementData) {
        this.model = model;
        this.ackStatus = ackStatus;
        this.globalHeader = new GlobalHeader();
        this.expectedAcknowledgementData = expectedAcknowledgementData;
    }

    public ClickACKAndVerifyACKFormPreviewFeature(InboxComponentModel model, String ackStatus, List<Map<String, String>> expectedAcknowledgementData, UserType userType) {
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
            for(Map<String, String> section: expectedAcknowledgementData) {
                page.getBoxPreviewerComponent().verifyE2BData(section);
            }
        }
        page.getBoxPreviewerComponent().downloadPDF();
    }
}