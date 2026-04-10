package domain.web.featuresimpl.caseintake.inboxrecord;

import data.dto.SDDto;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.IBoxPreviewerComponent;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import repository.e2b.TableRowData;
import utils.JavaScriptFunction;

import java.util.List;
import java.util.Map;

public class VerifyE2BBoxPreviewerDataFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IInboxItemRecordPage page;
    private final SDDto sdDto;
    private Map<String, String> expectedData;
    private List<TableRowData> expectedRowData;
    private final boolean isDownloadPDF;

    public VerifyE2BBoxPreviewerDataFeature(InboxComponentModel model, SDDto sdDto, Map<String, String> expectedData) {
        this.model = model;
        this.expectedData = expectedData;
        this.isDownloadPDF = true;
        this.sdDto = sdDto;
    }

    public VerifyE2BBoxPreviewerDataFeature(InboxComponentModel model, SDDto sdDto, List<TableRowData> expectedRowData) {
        this.model = model;
        this.expectedRowData = expectedRowData;
        this.isDownloadPDF = true;
        this.sdDto = sdDto;
    }
    public VerifyE2BBoxPreviewerDataFeature(InboxComponentModel model, SDDto sdDto, List<TableRowData> expectedRowData, boolean isDownloadPDF) {
        this.model = model;
        this.expectedRowData = expectedRowData;
        this.isDownloadPDF = isDownloadPDF;
        this.sdDto = sdDto;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        JavaScriptFunction.scrollDown(500);
        IBoxPreviewerComponent documentPreviewerComponent = page.getSourceDocumentsComponent().openDocument(sdDto.getFileName()).getDocumentPreviewerComponent();
        documentPreviewerComponent.verifyBoxPreviewerComponentDisplayed(true);
        JavaScriptFunction.scrollUp(500);
        if (expectedData != null) {
            documentPreviewerComponent.verifyE2BData(expectedData);
        } else {
            documentPreviewerComponent.verifyE2BData(expectedRowData);
        }
        if (isDownloadPDF) {
            documentPreviewerComponent.downloadPDF();
        }
        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
    }
}
