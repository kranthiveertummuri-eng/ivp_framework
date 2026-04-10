package domain.web.featuresimpl.globalheader;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import lombok.extern.java.Log;
import utils.LocalizationUtils;

import static utils.JavaScriptFunction.waitForHTML;

@Log
public class AssignToSelfThroughMultifunctionalMenu_Impl implements Feature {
    @Override
    public void init() {
    }

    @Override
    public void execute() {
        waitForHTML();
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickMenuItem(LocalizationUtils.translate(UIStrings.ASSIGN_TO_SELF));
    }

}