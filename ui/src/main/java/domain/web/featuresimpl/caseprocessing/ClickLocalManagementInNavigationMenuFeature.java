package domain.web.featuresimpl.caseprocessing;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import lombok.extern.java.Log;

@Log
public class ClickLocalManagementInNavigationMenuFeature implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnLocalManagementUnderCsrNavigationWidget();
    }

}