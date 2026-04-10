package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.picklists.ProductIndicatorSnowflake;
import domain.web.page_objects_unified.pages.IGlobalFormsFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;

public class ProceedRecordGlobalFormsOverlay implements IProceedRecordGlobalFormsOverlay {

    SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    OverlaysComponent overlaysComponent = new OverlaysComponent(parent);

    @Override
    public IProceedRecordGlobalFormsOverlay selectOptionToProceed(ProductIndicatorSnowflake option) {
        overlaysComponent.selectRadioButton(option.getLabelLocalized());
        return UnifiedPageFactory.getProceedRecordGlobalFormsOverlay();
    }


    @Override
    public IGlobalFormsFullView clickProceed() {
        overlaysComponent.clickButton(UIStrings.PROCEED);
        return UnifiedPageFactory.getGlobalFormsFullView();
    }
}
