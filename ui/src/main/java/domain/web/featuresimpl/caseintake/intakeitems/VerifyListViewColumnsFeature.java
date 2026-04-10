package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import data.models.caseintake.InboxComponentModel;

import java.util.List;

public class VerifyListViewColumnsFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final TableFeature tableFeature;
    private final List<String> columns;
    private final ItemsCategory listViewCategory;


    public VerifyListViewColumnsFeature(InboxComponentModel model, ItemsCategory listViewCategory, InboxComponentModel inboxItemModel, List<String> columns) {
        this.model = model;
        this.tableFeature = new TableFeature(inboxItemModel);
        this.columns = columns;
        this.listViewCategory = listViewCategory;
    }

    @Override
    public void init() {
        openIntakeItemsTable(listViewCategory, model);
    }

    @Override
    public void execute() {
        tableFeature.verifyColumns(columns);
    }
}
