package domain.web.featuresimpl.caseintake.intakeitems;

import data.dto.DuplicateSearchReferencesDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.IIntakeSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class FillReferencesInfoOnIntakeSearchFeature implements Feature {
    private final DuplicateSearchReferencesDto duplicateSearchReferencesDto;
    private final IIntakeSearchPage intakeSearchPage = UnifiedPageFactory.getIntakeSearchPage();

    public FillReferencesInfoOnIntakeSearchFeature(DuplicateSearchReferencesDto duplicateSearchReferencesDto) {
        this.duplicateSearchReferencesDto = duplicateSearchReferencesDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        if (null != duplicateSearchReferencesDto.getCaseNumber()) {
            intakeSearchPage.fillReferencesCaseNumber(duplicateSearchReferencesDto.getCaseNumber());
        }
    }
}