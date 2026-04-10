package domain.web.featuresimpl.caseintake.inboxitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import data.models.caseintake.InboxComponentModel;

public class VerifyInboxRow extends InboxItemBaseFeature implements Feature {

    private final TableFeature tableFeature;
    private final InboxComponentModel model;

    public VerifyInboxRow(InboxComponentModel model) {
        this.tableFeature = new TableFeature(model);
        this.model = model;
    }

    @Override
    public void init() {
        openInboxItemsPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        tableFeature.verifyRow();
    }
}