package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.GridComponent;
import org.testng.Assert;
import utils.JavaScriptFunction;

import java.time.Duration;
import java.util.ArrayList;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public class StudyProductGroupFullView implements IStudyProductGroupFullView {
    private final SelenideElement parent = $x("//*[@role='tabpanel'][@aria-expanded='true']//section[contains(@class, 'tabContent active')]");
    ElementsCollection allElements = $$x("//div[@class='slds-col slds-large-size_6-of-12 slds-medium-size_6-of-12 slds-small-size_6-of-12']//*[@class='slds-form-element slds-form-element_stacked']/span[@class='slds-form-element__label']");
    SelenideElement date1 = $x("//*[text()='Unblinding Date']/following-sibling::div/lightning-formatted-text");
    SelenideElement username = $x("//span[text()='User']/following-sibling::div");
    //SelenideElement unblindedDate = $x("//span[text()='Unblinding Date']/following-sibling::div");
    SelenideElement unblindedDate = $x("(//*[text()='Unblinding Date'])[2]//following::div/lightning-formatted-date-time");
    ElementsCollection studyInfo = $$x("//div[contains(@class,'IVPBASEStudyBrowserLauncher')]//following::*[@class='slds-form-element__label']");

    GridComponent gridComponent = new GridComponent(parent);

    @Override
    public IStudyProductGroupFullView verifyStudyProtocolPhase() {
        SelenideElement protocolPhase = $x("//span[text()='Study Protocol Phase']/following-sibling::div/lightning-formatted-text");
        String username1 = protocolPhase.shouldBe(Condition.visible, Duration.ofSeconds(10)).getText();
        Assert.assertTrue(!username1.trim().isEmpty() || !username1.trim().isBlank());
        return UnifiedPageFactory.getStudyProductGroupFullView();
    }

    @Override
    public IStudyProductGroupFullView verifyDateFormatOfUnblindingDate() {
        String date[] = date1.shouldBe(Condition.visible, Duration.ofSeconds(10)).getText().split(",");
        String dateRegEx = "([0-9]{1,2})[/]([0-9]{1,2})[/]([0-9]{4})";
        String timeRegEx = "([0-9]{1,2})[:]([0-9]{1,2})[ ]([A-P]{2})";
        Assert.assertTrue(date[0].trim().matches(dateRegEx));
        Assert.assertTrue(date[1].trim().matches(timeRegEx));
        return UnifiedPageFactory.getStudyProductGroupFullView();
    }

    @Override
    public IStudyProductGroupFullView verifyUserNameValue(String userValue2) {
        SelenideElement userValue = $x("//*[text()='User']/following-sibling::div//a");
        String userValue1 = userValue.shouldBe(Condition.visible, Duration.ofSeconds(10)).getText();
        Assert.assertEquals(userValue1, userValue2);
        return UnifiedPageFactory.getStudyProductGroupFullView();
    }

    @Override
    public IStudyProductGroupFullView verifyStudyArm() {
        SelenideElement studyAlarm = $x("//span[text()='Study Arm']/following-sibling::div/lightning-formatted-text");
        String username1 = studyAlarm.shouldBe(Condition.visible, Duration.ofSeconds(10)).getText();
        Assert.assertTrue(username1.trim().isEmpty() || username1.trim().isBlank());
        return UnifiedPageFactory.getStudyProductGroupFullView();
    }

    @Override
    public IStudyProductGroupFullView verifyinformationFields(String field, String value) {
        SelenideElement fieldLocator = $x("//span[text()='" + field + "']/following-sibling::div/lightning-formatted-text");
        String fieldvalue = fieldLocator.shouldBe(Condition.visible, Duration.ofSeconds(10)).getText();
        Assert.assertEquals(fieldvalue, value);
        return UnifiedPageFactory.getStudyProductGroupFullView();
    }

    @Override
    public IStudyProductGroupFullView verifyStartDateActual() {
        SelenideElement startDate = $x("//span[text()='Start Date Actual']/following-sibling::div");
        String username1 = startDate.shouldBe(Condition.visible, Duration.ofSeconds(10)).getText();
        Assert.assertTrue(username1.trim().isEmpty() || username1.trim().isBlank());
        return UnifiedPageFactory.getStudyProductGroupFullView();
    }

    @Override
    public IStudyProductGroupFullView verifyEndDateActual() {
        SelenideElement endDate = $x("//span[text()='End Date Actual']/following-sibling::div");
        String username1 = endDate.shouldBe(Condition.visible, Duration.ofSeconds(10)).getText();
        Assert.assertTrue(username1.trim().isEmpty() || username1.trim().isBlank());
        return UnifiedPageFactory.getStudyProductGroupFullView();
    }

    @Override
    public IStudyProductGroupFullView verifyBlindingType() {
        SelenideElement blindingType = $x("//span[text()='Blinding Type']/following-sibling::div/lightning-formatted-text");
        String username1 = blindingType.shouldBe(Condition.visible, Duration.ofSeconds(10)).getText();
        Assert.assertTrue(!username1.trim().isEmpty() || !username1.trim().isBlank());
        return UnifiedPageFactory.getStudyProductGroupFullView();
    }

    @Override
    public IStudyProductGroupFullView verifyStudyBlindBroken() {
        SelenideElement blindingType = $x("//span[text()='Blinding Status']/following-sibling::div");
        String username1 = blindingType.shouldBe(Condition.visible, Duration.ofSeconds(10)).getText();
        Assert.assertTrue(!username1.trim().isEmpty() || !username1.trim().isBlank());
        return UnifiedPageFactory.getStudyProductGroupFullView();
    }


    @Override
    public IStudyProductGroupFullView verifyUsernameExist(Boolean blank) {
        String username1 = username.shouldBe(Condition.visible, Duration.ofSeconds(10)).getText();
        if (blank == true) {
            Assert.assertTrue(username1.trim().isEmpty() || username1.trim().isBlank());
        } else if (blank == false) {
            Assert.assertTrue(!username1.trim().isEmpty() || !username1.trim().isBlank());
        }
        return UnifiedPageFactory.getStudyProductGroupFullView();
    }

    @Override
    public IStudyProductGroupFullView verifyUnblindingDateExist(Boolean blank) {
        String date = unblindedDate.shouldBe(Condition.visible, Duration.ofSeconds(10)).getText();
        if (blank == false) {
            Assert.assertTrue(!date.trim().isEmpty() || !date.trim().isBlank());
        } else if (blank == true) {
            Assert.assertTrue(date.trim().isEmpty() || date.trim().isBlank());
        }
        return UnifiedPageFactory.getStudyProductGroupFullView();
    }

    @Override
    public IStudyProductGroupFullView verifyStudyInfoColumns(ArrayList<String> list1) {
        studyInfo.get(1).shouldBe(Condition.visible, Duration.ofSeconds(10));
        ArrayList<String> list = new ArrayList<>();
        int count = studyInfo.size();
        for (int i = 0; i < count; i++) {
            if (!studyInfo.get(i).getText().trim().isEmpty() || !studyInfo.get(i).getText().trim().isBlank()) {
                list.add(studyInfo.get(i).getText());
            }
        }
        System.out.println("Actual - " + list.toString() + "Size - " + list.size());
        Assert.assertEquals(list, list1);
        return UnifiedPageFactory.getStudyProductGroupFullView();
    }

    @Override
    public IStudyFullView verifyGridText(String labelName, String linkValue) {
        Selenide.sleep(15000);
        JavaScriptFunction.waitForPageLoad();
        SelenideElement gridLink = $x("//div[@class='oneWorkspaceTabWrapper']//div[@class='windowViewMode-maximized active lafPageHost']//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//*[text()='" + linkValue + "']");
        if (linkValue.trim().isEmpty() || linkValue.trim().isBlank()) {
            gridLink = $x("(//section[@class='tabContent active' or contains(@class,'tabContent active')]//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//lightning-base-formatted-text)[2]");

        }
        gridLink.shouldBe(visible, Duration.ofSeconds(15));
        return UnifiedPageFactory.getStudyFullView();
    }

}
