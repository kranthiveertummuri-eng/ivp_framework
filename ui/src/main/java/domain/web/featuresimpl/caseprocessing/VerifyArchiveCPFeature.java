package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.pageobjects.pages.caseprocessing.caseitems.CaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caseitems.ICaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import data.models.caseintake.InboxComponentModel;

import static data.enums.caseprocessing.ArchiveCPJustification.CASE_COMPLETE;

public class VerifyArchiveCPFeature extends CaseItemRecordBasePage implements Feature {

    private ICaseItemsPage page = new CaseItemsPage();
    private InboxComponentModel model;
    private boolean isArchived;

    public VerifyArchiveCPFeature(InboxComponentModel model, boolean isArchived) {
        this.model = model;
        this.isArchived = isArchived;
    }

    @Override
    public void init() {
        openCaseListView(ItemsCategory.ALL_CASES);
    }

    @Override
    public void execute() {
        TableFeature tableFeature = new TableFeature(model);
        tableFeature.searchRecord(model.getCaseItem());
        tableFeature.isItemPresent();
        page.pageHeader().clickArchiveBtn();
        page.verifyToasterMessage("Select at least one record.");
        page.closeToaster();
        tableFeature.selectRow();
        page.pageHeader()
                .clickArchiveBtn()
                .verifyPopupOpen()
                .selectJustification(CASE_COMPLETE)
                .save()
                .verifyErrorMessage(model.getCaseNumber());
    }
}