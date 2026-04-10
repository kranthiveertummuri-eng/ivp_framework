package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class FillCaseNumberOnDuplicateSearchFeature implements Feature {
    private final String caseNumber;
    private final IDuplicateSearchPage duplicateSearchPage = UnifiedPageFactory.getDuplicateSearchPage();

    public FillCaseNumberOnDuplicateSearchFeature(String caseNumber) {
        this.caseNumber = caseNumber;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        duplicateSearchPage.expandSearchFilters();
        if (Objects.nonNull(caseNumber))
            duplicateSearchPage.fillCaseNumber(caseNumber);
    }
}