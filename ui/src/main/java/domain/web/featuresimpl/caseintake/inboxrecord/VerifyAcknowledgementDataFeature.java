package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.UserType;
import domain.web.featuresimpl.Feature;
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
import java.util.Map;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyAcknowledgementDataFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IInboxItemRecordPage page;
    IAckPrintPreviewTab previewTab;
    IGlobalHeader globalHeader;
    private String ackStatus;
    private String e2bType;
    private Map<String, String> expectedData;
    private IRecordPageHeader<InboxItemRecordPage> pageHeader;
    private UserType apiUser;

    public VerifyAcknowledgementDataFeature(InboxComponentModel model, String ackStatus, String e2bType, Map<String, String> expectedData) {
        this(model, ackStatus, e2bType, expectedData, UserType.STANDARD_USER);
    }

    public VerifyAcknowledgementDataFeature(InboxComponentModel model, String ackStatus, UserType userType) {
        this.model = model;
        this.ackStatus = ackStatus;
        this.globalHeader = new GlobalHeader();
        this.apiUser = userType;
    }

    public VerifyAcknowledgementDataFeature(InboxComponentModel model, String ackStatus, String e2bType, Map<String, String> expectedData, UserType userType) {
        this.model = model;
        this.ackStatus = ackStatus;
        this.e2bType = e2bType;
        this.globalHeader = new GlobalHeader();
        this.expectedData = expectedData;
        this.apiUser = userType;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
        waitForHTML(Duration.ofSeconds(120));

        previewTab = CaseIntakePageFactory.getAckPrintPreviewTab();
        pageHeader = page.recordPageHeader();
    }

    @Override
    public void execute() {
        pageHeader.verifyACKStatusDisplayed(ackStatus);
        pageHeader.verifyACKStatus(ackStatus).verifyACKImage(ackStatus);
        String decodedAckFileId = SOQLHelpers.getDecodedAckFileIdByInboxId(model.getId(), apiUser);
        Assert.assertNotNull(decodedAckFileId);

//        if (e2bType.contains("R3"))
//            previewTab.verifyACKDecodedDataForR3(expectedData);
//        else {
//            previewTab.verifyACKDecodedDataForR2(expectedData);
//        }
    }
}
