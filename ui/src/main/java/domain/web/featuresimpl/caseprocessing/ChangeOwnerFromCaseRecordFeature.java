package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.pageobjects.pages.caseprocessing.caseitems.CaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caseitems.ICaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import data.models.caseintake.InboxComponentModel;

import static data.enums.caseintake.ItemsCategory.ALL_CASES;
import static utils.JavaScriptFunction.waitForHTML;

public class ChangeOwnerFromCaseRecordFeature extends CaseItemRecordBasePage implements Feature {
    private ICaseItemsPage page = new CaseItemsPage();
    private InboxComponentModel model;
    private ItemsCategory category;
    private final String owner;
    public ChangeOwnerFromCaseRecordFeature(InboxComponentModel model, String owner) {
        this.model = model;
        this.owner = owner;
        this.category=ALL_CASES;
    }
    public ChangeOwnerFromCaseRecordFeature(InboxComponentModel model, String owner, ItemsCategory category) {
        this.model = model;
        this.owner = owner;
        this.category = category;
    }
    @Override
    public void init() {
        openCaseListView(category);
    }

    @Override
    public void execute() {
        TableFeature tableFeature = new TableFeature(model);
        tableFeature.searchRecord(model.getCaseItem());
        tableFeature.isItemPresent();
        tableFeature.selectRow();
        waitForHTML();
        page.changeOwner()
             .selectOwner(owner)
             .save();
    }
}
