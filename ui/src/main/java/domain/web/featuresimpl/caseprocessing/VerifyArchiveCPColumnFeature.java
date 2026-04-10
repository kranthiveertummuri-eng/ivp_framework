package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.pageobjects.components.caseintake.NavigationMenu;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.caseprocessing.caseitems.ICaseItemsPage;

import java.util.List;

public class VerifyArchiveCPColumnFeature extends IntakeRecordBaseFeature implements Feature {

    private List<String> columnList;

    public VerifyArchiveCPColumnFeature(List<String> columnList) {
        this.columnList = columnList;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        new GlobalHeader().closeAllTabs();
        ICaseItemsPage caseItemsPage = new NavigationMenu().openCaseItem();
        caseItemsPage.pageHeader()
                .openCategory(ItemsCategory.ALL_CASES.getCategory());
        caseItemsPage.pageHeader().openSelectedFieldsOverlay()
                .addFieldsToDisplay(columnList).save();
        caseItemsPage.verifyArchivedColumns(columnList);
    }
}