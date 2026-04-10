package domain.web.featuresimpl.caseintake.product;

import data.dto.CPDSearchFieldsForDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyCpdSearchFieldValuesFeature implements Feature {

    private final CPDSearchFieldsForDto cpdSearchFieldsForDto;

    public VerifyCpdSearchFieldValuesFeature(CPDSearchFieldsForDto cpdSearchFieldsForDto) {
        this.cpdSearchFieldsForDto = cpdSearchFieldsForDto;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCPDBrowserOverlay()
                .verifyAllFields(cpdSearchFieldsForDto);
    }

}
