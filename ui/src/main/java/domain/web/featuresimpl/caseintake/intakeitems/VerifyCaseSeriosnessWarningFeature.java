package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.ICaseOverviewComponent;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifyCaseSeriosnessWarningFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private ICaseOverviewComponent caseComponent;
    private boolean isWarningDisplayed;

    public VerifyCaseSeriosnessWarningFeature(InboxComponentModel model, boolean isWarningDisplayed) {
        this.model = model;
        this.isWarningDisplayed = isWarningDisplayed;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        caseComponent = page.getCaseOverviewComponent();
        if (isWarningDisplayed) {
            caseComponent.isWarningSeriosnessMessageDisplayed(true)
                    .clickSeriosnessMenuButton()
                    .verifySeriosnessCriteriaWarning();
        } else {
            caseComponent.isWarningSeriosnessMessageDisplayed(false);
        }
    }
}