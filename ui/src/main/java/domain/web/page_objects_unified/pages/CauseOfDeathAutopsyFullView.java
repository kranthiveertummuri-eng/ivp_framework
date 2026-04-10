package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.pageobjects.components.FullViewComponent;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class CauseOfDeathAutopsyFullView implements ICauseOfDeathAutopsyFullView {

    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')] | .//div[@class='oneWorkspace active hasFixedFooter hasActiveSubtab navexWorkspace']");
    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);

    @Override
    public ICauseOfDeathAutopsyFullView verifyCauseOfDeathAutopsyResult(String deathAutopsyResultValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Cause of Death / Autopsy Result", deathAutopsyResultValue);
        return UnifiedPageFactory.getCauseOfDeathAutopsyFullViewPage();
    }

    @Override
    public ICauseOfDeathAutopsyFullView verifyDescriptionAsReported(String descriptionValue) {
        TimeUtils.tryWaitUntil(() -> descriptionValue.equals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.DESCRIPTION_AS_REPORTED))));
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.DESCRIPTION_AS_REPORTED)), descriptionValue);
        return UnifiedPageFactory.getCauseOfDeathAutopsyFullViewPage();
    }

    @Override
    public ICauseOfDeathAutopsyFullView verifyMedDRALLTField(String medDRALLTValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "MedDRA LLT", medDRALLTValue);
        return UnifiedPageFactory.getCauseOfDeathAutopsyFullViewPage();
    }

    @Override
    public ICauseOfDeathAutopsyFullView verifyMedDRAPTField(String medDRAPTValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "MedDRA PT", medDRAPTValue);
        return UnifiedPageFactory.getCauseOfDeathAutopsyFullViewPage();
    }
}
