package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.pageobjects.components.caseintake.NavigationMenu;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.InboxComponentModel;


public class VerifyIsIntakeDisplayedFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final IGlobalHeader globalHeader;
    private boolean isIntakeDisplayed;

    public VerifyIsIntakeDisplayedFeature(InboxComponentModel model, boolean isIntakeDisplayed) {
        this.model = model;
        this.globalHeader = CaseIntakePageFactory.getWrappedGlobalHeader();
        this.isIntakeDisplayed = isIntakeDisplayed;
    }

    @Override
    public void init() {
        openIntakeListView(ItemsCategory.GENERAL);
    }

    @Override
    public void execute() {
        InboxComponentModel intakeModel = getIntakeByInbox(model);
        TableFeature tableFeature = new TableFeature(intakeModel);

        if (!globalHeader.isTabOpen(intakeModel.getIntakeItem())) {

            globalHeader
                    .closeAllTabs(intakeModel.getIntakeItem());

            new NavigationMenu()
                    .openIntakeItem()
                    .pageHeader()
                    .openCategory(ItemsCategory.GENERAL.getCategory());
            tableFeature.searchRecord(intakeModel.getIntakeItem());

            if (isIntakeDisplayed) {
                tableFeature.verifyRow();
            } else {
                tableFeature.verifyRowMissing();
            }
        }
    }
}