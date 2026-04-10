package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;

public class NavigateToWorkListForIntake extends IntakeRecordBaseFeature implements Feature {

    private final ItemsCategory itemsCategory;

    public NavigateToWorkListForIntake(ItemsCategory itemsCategory) {
        this.itemsCategory = itemsCategory;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        openIntakeListView(itemsCategory);
    }
}
