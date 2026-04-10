package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.CaseComponentModel;

import java.util.Objects;

public class FillCaseOverviewInfoOnDuplicateSearchFeature implements Feature {
    private final CaseComponentModel caseOverviewModel;
    private final IDuplicateSearchPage duplicateSearchPage = UnifiedPageFactory.getDuplicateSearchPage();

    public FillCaseOverviewInfoOnDuplicateSearchFeature(CaseComponentModel caseOverviewModel) {
        this.caseOverviewModel = caseOverviewModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (Objects.nonNull(caseOverviewModel.getLocalReceiptDate()))
            duplicateSearchPage.fillOverviewLocalReceiptDate(caseOverviewModel.getLocalReceiptDate());
        if (Objects.nonNull(caseOverviewModel.getCaseType())) {
            duplicateSearchPage.fillCaseType(caseOverviewModel.getCaseType().getLabelLocalized());
        }
    }
}