package domain.web.featuresimpl.caseintake.duplicatesearch;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyAlertMessagePresence implements Feature {
    private final String alertMessage;
    private final Boolean isDisplayed;

    public VerifyAlertMessagePresence(String alertMessage, Boolean isDisplayed){
        this.alertMessage = alertMessage;
        this.isDisplayed = isDisplayed;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getDuplicateSearchPage()
                .verifyAlertMessagePresence(alertMessage, isDisplayed);
    }
}