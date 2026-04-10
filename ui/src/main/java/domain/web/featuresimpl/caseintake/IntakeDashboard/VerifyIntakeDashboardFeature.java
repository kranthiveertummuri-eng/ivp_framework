package domain.web.featuresimpl.caseintake.IntakeDashboard;


import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.InboxRecordBaseFeature;
import domain.web.pageobjects.components.caseintake.NavigationMenu;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeDashboard.IIntakeDashboardPage;

import java.util.List;

public class VerifyIntakeDashboardFeature extends InboxRecordBaseFeature implements Feature {
    private IIntakeDashboardPage page;
    private List<String> fieldsToVerify;

    GlobalHeader globalHeader = new GlobalHeader();

    public VerifyIntakeDashboardFeature(List<String> fieldsToVerify) {
        this.fieldsToVerify=fieldsToVerify;
    }

    @Override
    public void init() {
        new NavigationMenu()
                .openIntakeDashboard()
                .pageHeader();
        globalHeader.closeAllTabs();
    }

    @Override
    public void execute() {
        page= CaseIntakePageFactory.getIntakeDashboardPage()
                .verifyIntakeDashboardText().verifyIntakeDashboardTexts(fieldsToVerify);
    }
}