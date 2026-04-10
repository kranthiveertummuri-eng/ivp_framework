package domain.web.pageobjects.pages.caseintake.intakeDashboard;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import lombok.extern.java.Log;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.switchTo;

@Log
public class IntakeDashboardPage implements IIntakeDashboardPage {
    private final SelenideElement parent = $x("//div[@class='workspaceManager navexWorkspaceManager']"),
            boxPreviewAppFrame = parent.$x(".//iframe[@title='dashboard']"),
    intakeDashboard = parent.$x(".//div//h1[text()='"+ LocalizationUtils.translate("Intake Dashboard") +"']");


    @Override
    public IIntakeDashboardPage verifyIntakeDashboardText() {
        intakeDashboard.shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return CaseIntakePageFactory.getIntakeDashboardPage();
    }
    @Override
    public IIntakeDashboardPage verifyIntakeDashboardTexts(List<String> fields) {
        switchTo().frame(boxPreviewAppFrame.shouldBe(visible, Duration.ofSeconds(60)));
        fields.forEach(d->
                    $x(".//*[text()='"+LocalizationUtils.translate(d)+"']").shouldBe(visible, TimeUtils.TIMEOUT_XL)
        );
        switchTo().defaultContent();
        return CaseIntakePageFactory.getIntakeDashboardPage();
    }
}