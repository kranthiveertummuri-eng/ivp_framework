package domain.web.featuresimpl.caseintake.intakeitems;

import data.dto.DuplicateSearchReferencesDto;
import data.models.caseintake.ReportersComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class FillReferencesInfoOnDuplicateSearchFeature implements Feature {
    private final DuplicateSearchReferencesDto duplicateSearchReferencesDto;
    private final IDuplicateSearchPage duplicateSearchPage = UnifiedPageFactory.getDuplicateSearchPage();

    public FillReferencesInfoOnDuplicateSearchFeature(DuplicateSearchReferencesDto duplicateSearchReferencesDto) {
        this.duplicateSearchReferencesDto = duplicateSearchReferencesDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (null != duplicateSearchReferencesDto.getCaseNumber()) {
            duplicateSearchPage.fillCaseNumber(duplicateSearchReferencesDto.getCaseNumber());
        }
    }
}