package domain.web.featuresimpl.caseintake.inboxitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.Map;

public class VerifyBulkOwnerChangeErrorFeature extends InboxItemBaseFeature implements Feature {
    Map<String, String> verificationMap;
    int rows;

    public VerifyBulkOwnerChangeErrorFeature(Map<String, String> verificationMap, int rows) {
        this.verificationMap = verificationMap;
        this.rows = rows;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        for (Map.Entry<String, String> entry : verificationMap.entrySet()) {
            UnifiedPageFactory.getQuickActionsErrorOverlay().verifyDialogIsShown()
                    .verifyRecordErrorMessage(entry.getKey(), entry.getValue());
        }
        UnifiedPageFactory.getQuickActionsErrorOverlay().clickOnClose();
        for (Map.Entry<String, String> entry : verificationMap.entrySet()) {
            CaseIntakePageFactory.getWrappedInboxItems()
                    .verifyInboxErrorMessage(entry.getKey(), entry.getValue());
        }
        CaseIntakePageFactory.getWrappedInboxItems().clickInShowErrorButton(rows);
        UnifiedPageFactory.getQuickActionsErrorOverlay().verifyDismissDisabled()
                .verifyTableSize(rows)
                .clickOnSelectAll()
                .clickOnDismissAndCloseButton()
                .verifyDialogIsNotShown();
    }
}