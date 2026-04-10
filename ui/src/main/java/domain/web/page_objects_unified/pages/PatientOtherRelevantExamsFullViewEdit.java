package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$x;

public class PatientOtherRelevantExamsFullViewEdit implements IPatientOtherRelevantExamsFullViewEdit {

    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");
    private final SelenideElement examDate = parent.$x(".//*[text()='Exam Date']/parent::*//input");
    private final SelenideElement examResultEval = parent.$$("label").findBy(text("Exam Results and Evaluation")).parent().$x(".//textarea");

    @Override
    public IPatientOtherRelevantExamsFullViewEdit setExamDate(String examDateValue) {
        examDate.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(examDateValue);
        return UnifiedPageFactory.getPatientOtherRelevantExamsFullViewEditPage();
    }

    @Override
    public IPatientOtherRelevantExamsFullViewEdit clearExamDate() {
        examDate.shouldBe(Condition.visible, Duration.ofSeconds(3)).clear();
        return UnifiedPageFactory.getPatientOtherRelevantExamsFullViewEditPage();
    }

    @Override
    public IPatientOtherRelevantExamsFullViewEdit setExamResultAndEvaluation(String examResultEvalValue) {
        examResultEval.shouldBe(Condition.visible, Duration.ofSeconds(3)).setValue(examResultEvalValue);
        return UnifiedPageFactory.getPatientOtherRelevantExamsFullViewEditPage();
    }


}
