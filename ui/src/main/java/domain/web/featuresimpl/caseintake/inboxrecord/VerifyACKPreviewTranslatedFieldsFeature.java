package domain.web.featuresimpl.caseintake.inboxrecord;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.IBoxPreviewerComponent;
import domain.web.pageobjects.components.caseintake.IRecordPageHeader;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.InboxItemRecordPage;
import org.apache.commons.lang3.tuple.Triple;

import java.time.Duration;
import java.util.List;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyACKPreviewTranslatedFieldsFeature extends InboxRecordBaseFeature implements Feature {

    private IInboxItemRecordPage page;
    List<String> addReportInfo;
    List<Triple<String, String, String>> translatedValuesAll;
    String ackStatus;

    public VerifyACKPreviewTranslatedFieldsFeature(String ackStatus, List<String> addReportInfo, List<Triple<String, String, String>> translatedValuesAll) {
        this.addReportInfo = addReportInfo;
        this.translatedValuesAll = translatedValuesAll;
        this.ackStatus = ackStatus;
    }

    @Override
    public void init() {
        page = UnifiedPageFactory.getWrappedInboxItemRecord();
        waitForHTML(Duration.ofSeconds(120));
    }

    @Override
    public void execute() {
        IRecordPageHeader<InboxItemRecordPage> pageHeader = page.recordPageHeader();
        pageHeader.verifyACKStatusDisplayed(ackStatus);
        pageHeader.verifyACKStatus(ackStatus).verifyACKImage(ackStatus).clickACKStatus();
        IBoxPreviewerComponent boxPreviewerComponent = page.getBoxPreviewerComponent();
        boxPreviewerComponent.verifyBoxPreviewerComponentDisplayed(true);
        addReportInfo.forEach(boxPreviewerComponent::verifyBoxDisplayText);
        boxPreviewerComponent.verifyE2BDataAll(translatedValuesAll);
    }
}