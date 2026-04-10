package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import data.models.docprocessing.DocProcessingRequestModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import salesforce.SalesforceController;

import java.util.Objects;

import static data.picklists.DocumentExtractionStatusCIIB.COMPLETE;
import static utils.JavaScriptFunction.waitForHTML;


public class GetAS2DocProcessingResultsFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final DocProcessingRequestModel docProcessingRequestModel;
    private IInboxItemRecordPage page;

    public GetAS2DocProcessingResultsFeature(InboxComponentModel model, DocProcessingRequestModel docProcessingRequestModel) {
        this.model = model;
        this.docProcessingRequestModel = docProcessingRequestModel;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        SalesforceController.getDocProcessingResults(docProcessingRequestModel);
        waitForHTML();
        page.getUpdateNotificator().refresh();
        if (Objects.nonNull(docProcessingRequestModel.getSourceGroupTotal())
                && Objects.nonNull(getCurrentSourceGroupNumber())
                && Integer.parseInt(docProcessingRequestModel.getSourceGroupTotal()) == getCurrentSourceGroupNumber()
                && !COMPLETE.equals(page.recordPageHeader().getDocumentProcessingStatus())) {
            page.getUpdateNotificator().refresh();
        }
    }

    private Integer getCurrentSourceGroupNumber() {
        return docProcessingRequestModel.getSourceDocuments().get(0).getDocumentExtractionGroup();
    }
}
