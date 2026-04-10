package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.ICaseItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.util.List;

public class VerifyArchivePopulationColumnsCPFeature extends CaseItemRecordBasePage implements Feature {

    private List<String> columnList;
    private ICaseItemRecordPage page;
    private InboxComponentModel model;
    private boolean isArchived;

    public VerifyArchivePopulationColumnsCPFeature(InboxComponentModel model, List<String> columnList, boolean isArchived) {
        this.columnList = columnList;
        this.model = model;
        this.isArchived = isArchived;
    }

    @Override
    public void init() {
        page = openCaseListView(ItemsCategory.ALL_CASES);
    }

    @Override
    public void execute() {
        TableFeature tableFeature = new TableFeature(model);
        tableFeature.searchRecord(model.getCaseItem());
        tableFeature.isItemPresent();
        tableFeature.verifyArchivedCPItem(isArchived);
    }
}