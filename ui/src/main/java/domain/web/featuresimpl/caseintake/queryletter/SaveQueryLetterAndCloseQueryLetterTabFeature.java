package domain.web.featuresimpl.caseintake.queryletter;

import data.dto.QueryLetterWidgetDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.QueryLetterComponentModel;

public class SaveQueryLetterAndCloseQueryLetterTabFeature implements Feature {
    private final QueryLetterComponentModel queryLetterModel;
    private final QueryLetterWidgetDto queryLetterWidgetDto;

    public SaveQueryLetterAndCloseQueryLetterTabFeature(QueryLetterComponentModel queryLetterModel) {
        this.queryLetterModel = queryLetterModel;
        this.queryLetterWidgetDto = QueryLetterWidgetDto.builder().build();
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickSendQueryLetter()
                .populateQueryLetterFields(queryLetterModel)
                .clickSaveAndGetTimestampInLetterOwnerTimeZone(queryLetterModel)
                .verifyQueryLetterWasSavedSuccessfullyPopUpIsDisplayed();
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();

    }

}
