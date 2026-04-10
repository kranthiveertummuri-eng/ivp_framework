package domain.web.featuresimpl.caseintake.inboxitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.FeatureContext;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.InboxRecordBaseFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.SDTableFeature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import org.testng.Assert;
import utils.JavaScriptFunction;

import java.io.File;

public class DownloadPDFFromInboxRecordFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private SDTableFeature sdTableFeature;
    IInboxItemRecordPage page;
    boolean skipExecution = false;

    public DownloadPDFFromInboxRecordFeature(InboxComponentModel model, SDDto sdDto) {
        this.model = model;
        this.sdTableFeature = new SDTableFeature(sdDto);
    }

    @Override
    public void init() {
        if (FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILE) != null) {
            skipExecution = true;
            return;
        }
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        if (skipExecution) return;

        sdTableFeature.selectSDForPreviewing();
        JavaScriptFunction.scrollDown(500);
        page.getBoxPreviewerComponent().verifyBoxPreviewerComponentDisplayed(true);
        JavaScriptFunction.scrollUp(500);

        File pdfFile = page.getBoxPreviewerComponent().downloadPDF();
        Assert.assertNotNull(pdfFile, "PDF file was not downloaded.");

        FeatureContext.addObjectToContext(FeatureContext.Entity.PDF_FILE, pdfFile);
    }
}
