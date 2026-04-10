package domain.web.featuresimpl.caseintake.audit_trail;

import com.codeborne.selenide.Selenide;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.InboxRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.NavigationMenu;
import domain.web.pageobjects.components.salesforce.GlobalHeader;

public class VerifyColumnValuesInAuditTrailFeature extends InboxRecordBaseFeature implements Feature {
    String intakeNumber;
    String intakeStatus;
    String actionTaken;
    public final GlobalHeader globalHeader = new GlobalHeader();

    public VerifyColumnValuesInAuditTrailFeature(String intakeNumber, String intakeStatus, String actionTaken) {
        this.intakeNumber = intakeNumber;
        this.intakeStatus = intakeStatus;
        this.actionTaken = actionTaken;

    }

    @Override
    public void init() {
        new NavigationMenu()
                .openAuditTrail()
                .pageHeader();
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getAuditTrailPage()
                .switchToFrame()
                .clickOnResetFilters()
                .clickOnObjectTypeLabel()
                .selectingObjectTypeCheckBox("Intake")
                .clickOnObjectIdLabel()
                .selectingAndInsertingObjectIDName("is", intakeNumber)
                .clickOnActionTakenByLabel()
                .selectingActionTakenBy(actionTaken)
                .verifyDataLoadingForAuditTrail(intakeNumber)
                .verifyChangeValueColumnText(intakeStatus);
        Selenide.switchTo().defaultContent();
    }
}