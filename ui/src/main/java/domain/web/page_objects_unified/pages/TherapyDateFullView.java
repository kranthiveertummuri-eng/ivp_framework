package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import utils.LocalizationUtils;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class TherapyDateFullView implements ITherapyDateFullView {
    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");


    @Override
    public ITherapyDateFullView verifyStartDate(String startDate) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(UIStrings.THERAPY_START_DATE), startDate);
        return UnifiedPageFactory.getTherapyDateFullViewPage();
    }

    @Override
    public ITherapyDateFullView verifyEndDate(String endDate) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(UIStrings.THERAPY_END_DATE), endDate);
        return UnifiedPageFactory.getTherapyDateFullViewPage();
    }

    @Override
    public ITherapyDateFullView verifyTherapyDuration(String duration, String durationUnit) {
        getCaseProcessingComponents(parent, this).verifyComboUnitInFullView(parent, "Device Therapy Duration", duration, durationUnit);
        return UnifiedPageFactory.getTherapyDateFullViewPage();
    }
}
