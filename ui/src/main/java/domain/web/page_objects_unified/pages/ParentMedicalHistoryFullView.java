package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.FullViewComponent;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;
import data.constans.UIStrings;

import static com.codeborne.selenide.Selenide.$x;

public class ParentMedicalHistoryFullView implements IParentMedicalHistoryFullView {
    private final SelenideElement parent = $x("(//*[@role='tabpanel'][@aria-expanded='true']//section[contains(@class, 'tabContent active')])[last()]");
    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);

    @Override
    public IParentMedicalHistoryFullView verifyConditionAsReported(String conditionAsReported) {
        TimeUtils.tryWaitUntil(() -> conditionAsReported.equals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.CONDITION_AS_REPORTED))));
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.CONDITION_AS_REPORTED)), conditionAsReported);
        return UnifiedPageFactory.getParentMedicalHistoryFullView();
    }
}
