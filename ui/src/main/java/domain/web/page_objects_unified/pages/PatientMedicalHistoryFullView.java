package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.FullViewComponent;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;
import data.constans.UIStrings;

import java.time.Duration;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class PatientMedicalHistoryFullView implements IPatientMedicalHistoryFullView {
    private final SelenideElement parent = $x("(//*[@role='tabpanel'][@aria-expanded='true']//section[contains(@class, 'tabContent active')])[last()]");
    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);
    private SelenideElement startDate = $x("//*[text()='" + LocalizationUtils.translate(UIStrings.PATIENT_MEDICAL_PRODUCT_HISTORY_START_DATE) + "']/parent::* //lightning-formatted-text");
    private SelenideElement endDate = $x("//*[text()='" + LocalizationUtils.translate(UIStrings.END_DATE) + "']/parent::* //lightning-formatted-text");

    @Override
    public IPatientMedicalHistoryFullView verifyConditionAsReported(String conditionAsReported) {
        TimeUtils.tryWaitUntil(() -> conditionAsReported.equals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.CONDITION_AS_REPORTED))));
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.CONDITION_AS_REPORTED)), conditionAsReported);
        return UnifiedPageFactory.getPatientMedicalHistoryFullView();
    }

    @Override
    public IPatientMedicalHistoryFullViewEdit clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return UnifiedPageFactory.getPatientMedicalHistoryFullViewEdit();
    }

    @Override
    public IPatientMedicalHistoryFullView verifyStartDate(String date) {
        startDate.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(exactText(date));
        return UnifiedPageFactory.getPatientMedicalHistoryFullView();
    }

    @Override
    public IPatientMedicalHistoryFullView verifyEndDate(String date) {
        endDate.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(exactText(date));

        return UnifiedPageFactory.getPatientMedicalHistoryFullView();
    }

}
