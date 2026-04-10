package domain.web.featuresimpl.caseintake.inboxrecord;

import com.codeborne.selenide.Selenide;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.UserType;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import helpers.SOQLHelpers;
import data.models.caseintake.InboxComponentModel;
import utils.JavaScriptFunction;
import utils.WaitUtils;

public class WaitUntilInboxDocumentProcessingStatusEqualsFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final DocumentExtractionStatusCIIB status;
    IGlobalHeader globalHeader;
    private final UserType user;

    public WaitUntilInboxDocumentProcessingStatusEqualsFeature(InboxComponentModel model, DocumentExtractionStatusCIIB status, UserType user) {
        this.model = model;
        this.status = status;
        this.user = user;
    }

    @Override
    public void init() {
        openInboxItemRecordPage(ItemsCategory.GENERAL, model);
        globalHeader = new GlobalHeader();
    }

    @Override
    public void execute() {
        SOQLHelpers.waitUntilInboxDocumentExtractionStatusEquals(model.getId(), status, user);
        Selenide.sleep(5000);
        globalHeader.refreshActiveTab();
        WaitUtils.waitForSpinnerToDisappear(180000);
        JavaScriptFunction.waitForHTML();
    }
}
