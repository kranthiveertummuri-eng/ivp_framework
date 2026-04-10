package domain.web.featuresimpl.caseprocessing;

import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class EditCaseFillAllFieldsAndSaveFeature implements Feature {

    private final CaseComponentModel caseComponentModel;

    public EditCaseFillAllFieldsAndSaveFeature(CaseComponentModel caseComponentModel) {
        this.caseComponentModel = caseComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage()
                .clickOnEditButton();

        UnifiedPageFactory.getCaseOverviewFullViewEdit()
                .fillFields(caseComponentModel)
                .clickOnSaveButtonFullView();
    }

}
