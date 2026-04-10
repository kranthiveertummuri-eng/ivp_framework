package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class PatientOtherRelevantExamsFullView implements IPatientOtherRelevantExamsFullView {

    private final SelenideElement parent = $x("//section[contains(@class,'tabContent active')]");

    @Override
    public IPatientOtherRelevantExamsFullView verifyExamDate(String examDateValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Exam Date", examDateValue);
        return UnifiedPageFactory.getPatientOtherRelevantExamsFullViewPage();
    }

    @Override
    public IPatientOtherRelevantExamsFullView verifyExamResultAndEvaluation(String examResultEvalValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Exam Results and Evaluation", examResultEvalValue);
        return UnifiedPageFactory.getPatientOtherRelevantExamsFullViewPage();
    }


}
