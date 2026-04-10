package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.FullViewEditComponent;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;
import data.constans.UIStrings;

import static com.codeborne.selenide.Selenide.$x;

public class ParentMedicalHistoryFullViewEdit implements IParentMedicalHistoryFullViewEdit {
    private SelenideElement parent = $x("(//div[contains(@class, 'windowViewMode-maximized active') or contains(@class, 'slds-modal__container')])[last()]");
    private final FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parent);


    @Override
    public IParentMedicalHistoryFullViewEdit setConditionAsReportedAndPressEnter(String conditionAsReported) {
        fullViewEditComponent.setValueToTextAreaFieldAndPressEnter(UIStrings.CONDITION_AS_REPORTED, conditionAsReported);
        return UnifiedPageFactory.getParentMedicalHistoryFullViewEdit();
    }

    @Override
    public IParentMedicalHistoryFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose() {
        Assert.assertTrue(fullViewEditComponent.checkIfEncodedSuccessfullyMessageExist());
        fullViewEditComponent.clickButton(UIStrings.CLOSE);
        return UnifiedPageFactory.getParentMedicalHistoryFullViewEdit();
    }

    @Override
    public IParentMedicalHistoryFullViewEdit verifyConditionAsReported(String conditionAsReported) {
        TimeUtils.tryWaitUntil(() -> conditionAsReported.equals(fullViewEditComponent.getFieldTextAreaText(LocalizationUtils.translate(UIStrings.CONDITION_AS_REPORTED))));
        Assert.assertEquals(fullViewEditComponent.getFieldTextAreaText(LocalizationUtils.translate(UIStrings.CONDITION_AS_REPORTED)), conditionAsReported);
        return UnifiedPageFactory.getParentMedicalHistoryFullViewEdit();
    }

    @Override
    public IParentMedicalHistoryFullViewEdit verifyConditionMedDraLLT(String conditionMedDraLLT) {
        TimeUtils.tryWaitUntil(() -> conditionMedDraLLT.equals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.CONDITION_MEDDRA_LLT))));
        Assert.assertEquals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.CONDITION_MEDDRA_LLT)), conditionMedDraLLT);
        return UnifiedPageFactory.getParentMedicalHistoryFullViewEdit();
    }

    @Override
    public IParentMedicalHistoryFullViewEdit verifyConditionMedDraPT(String conditionMedDraPT) {
        TimeUtils.tryWaitUntil(() -> conditionMedDraPT.equals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.CONDITION_MEDDRA_PT))));
        Assert.assertEquals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.CONDITION_MEDDRA_PT)), conditionMedDraPT);
        return UnifiedPageFactory.getParentMedicalHistoryFullViewEdit();
    }
}
