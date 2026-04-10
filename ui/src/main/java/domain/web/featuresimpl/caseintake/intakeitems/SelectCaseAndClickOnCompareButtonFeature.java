package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class SelectCaseAndClickOnCompareButtonFeature implements Feature {

    private final String caseNumber;

    public SelectCaseAndClickOnCompareButtonFeature(String caseNumber) {
        this.caseNumber = caseNumber;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getDuplicateSearchPage()
                .selectCaseAndClickOnCompareButton(caseNumber);
    }
}