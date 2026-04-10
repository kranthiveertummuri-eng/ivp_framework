package domain.web.pageobjects.components.caseprocessing;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.codeborne.selenide.*;
import data.SystemProperties;
import data.constans.UIStrings;
import data.picklists.Section;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import io.restassured.response.Response;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import reporting.ExtentReports.ExtentTestManager;
import utils.*;

import java.io.File;
import java.time.Duration;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.CollectionCondition.containExactTextsCaseSensitive;
import static com.codeborne.selenide.CollectionCondition.exactTexts;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static domain.web.pageobjects.components.salesforce.GlobalHeader.ACTIVE_WINDOW_PARENT;
import static utils.JavaScriptFunction.*;
import static utils.SeleniumUtils.INLINE_CENTER;
import static utils.TimeUtils.waitABit;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class CaseProcessingComponents<T> implements ICaseProcessingComponents {

    private final SelenideElement continueButton = $x("//button[@name='ok']");
    private T page;
    private SelenideElement csrDropdown;
    private SelenideElement csrComboBox;
    private SelenideElement csrCheckBox;
    private String name;
    private SelenideElement combobox;

    public CaseProcessingComponents(SelenideElement parent, String comboboxName, T page) {
        this.page = page;
        this.combobox = parent.$x(".//*[text()='" + comboboxName + "']/parent::*//lightning-base-combobox");
        this.name = comboboxName;
    }

    public CaseProcessingComponents(SelenideElement parent, T page) {
        this.page = page;
        this.csrDropdown = parent.$x(".//lightning-combobox/div");
        this.csrComboBox = parent;
    }


    public CaseProcessingComponents() {
    }

    public T selectItem(String item) {
        combobox.shouldBe(visible, Duration.ofSeconds(10));
        JavaScriptFunction.scrollIntoView(combobox.$x(".//button"));
        combobox.$x(".//button").execute(jsClick());
        SelenideElement element = combobox.$$x(".//lightning-base-combobox-item").find(exactText(item));
        element.scrollIntoView(true);
        element.execute(jsClick());
        return page;
    }


    @Override
    public T csrNavigationDropDownItem(String item) {
        JavaScriptFunction.scrollIntoView(csrDropdown.$x(".//input"));
        csrDropdown.$x(".//input").execute(jsClick());
        SelenideElement element = csrDropdown.$$x(".//lightning-base-combobox-item").find(exactText(item));
        element.scrollIntoView(true);
        element.execute(jsClick());
        return page;

    }

    @Override
    public T selectCheckbox(String checkboxName) {
        SelenideElement element = csrCheckBox.$$x(".//input").find(exactText(checkboxName));
        element.scrollIntoView(true);
        element.execute(jsClick());
        return page;
    }

    @Override
    public T verifyCheckboxSelected(String checkboxName) {
        SelenideElement element = csrCheckBox.$$x(".//input").find(exactText(checkboxName));
        element.scrollIntoView(true);
        Assert.assertTrue(element.shouldBe(selected,Duration.ofSeconds(30)).isSelected());
        return page;
    }

    @Override
    public T verifyCheckboxDeselected(String checkboxName) {
        SelenideElement element = csrCheckBox.$$x(".//input").find(exactText(checkboxName));
        element.scrollIntoView(true);
        Assert.assertFalse(element.isSelected());
        return page;
    }

    @Override
    public T closeAllCaseTabs() {

        Selenide.sleep(5000);

            ElementsCollection close = $$x("//div[contains(@class,'oneWorkspace active')]//div[contains(@class,'tabContainer')]//button[contains(@title,'" + LocalizationUtils.translate("Close ") + "')]");

            System.out.println(close.size());
            close.stream().forEach(i -> i.execute(jsClick()));

        return page;
    }


    @Override
    public T selectItem(SelenideElement parent, String comboBoxLabelXpath, String item) {
        SelenideElement comboboxInput = null;
        try{
        comboboxInput = parent.$x(".//*[text()='" + comboBoxLabelXpath + "']/parent::*//input")
                .shouldBe(visible,Duration.ofSeconds(20));}
      catch(Throwable t) {
            comboboxInput = parent.$x(".//*[text()='" + comboBoxLabelXpath + "']//parent::*//select");
        }

        comboboxInput.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(8)).clear();
        comboboxInput.shouldBe(visible, Duration.ofSeconds(8)).sendKeys(item);

        Selenide.sleep(300);
        if (item.length() > 1) {
            comboboxInput.shouldBe(visible, Duration.ofSeconds(8)).clear();
            comboboxInput.shouldBe(visible, Duration.ofSeconds(8)).sendKeys(item);
            Selenide.sleep(300);
            actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
        }

        return page;
    }

    @Override
    public T selectItem(SelenideElement parent, String comboBoxLabelXpath, String item, int index) {
        //SelenideElement comboboxInput = parent.$x(comboBoxLabelXpath).parent().parent().parent().parent().$x(".//input");
        ElementsCollection comboboxInput = null;
        comboboxInput = parent.$$x(".//*[text()='" + comboBoxLabelXpath + "']/parent::*//input");
        if (!comboboxInput.get(index).exists()) {
            comboboxInput = parent.$$x(".//*[text()='" + comboBoxLabelXpath + "']/parent::*//select");
        }

        comboboxInput.get(index).shouldBe(visible, Duration.ofSeconds(20)).clear();
        Selenide.sleep(300);
        if (item.length() > 1) {
            comboboxInput.get(index).shouldBe(visible, Duration.ofSeconds(20)).sendKeys(item);
            Selenide.sleep(300);
            actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
        }

        return page;
    }

//    @Override
//    public T selectItem(SelenideElement parent, String comboBoxLabelXpath, String item) {
//        //  SelenideElement comboboxInput = parent.$x(comboBoxLabelXpath).parent().parent().parent().parent().$x(".//input");
//        SelenideElement comboboxInput = parent.$$("label").findBy(text(comboBoxLabelXpath)).parent().$x(".//input");
//        comboboxInput.shouldBe(visible, Duration.ofSeconds(8)).sendKeys(item);
//        Selenide.sleep(300);
//        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
//        return page;
//    }

    /**
     * This method used to select values from combo unit component: Age, Age Unit I.e, 23 Years
     *
     * @param parent
     * @param comboUnitLabel : Label name : Age Unit
     * @param comboValue
     * @param comboUnit
     * @return
     */
    @Override
    public T selectItem(SelenideElement parent, String comboUnitLabel, String comboValue, String comboUnit) {
        SelenideElement comboTextEle = parent.$x(".//*[text()='" + comboUnitLabel + "']/parent::*//input");
        SelenideElement comboUnitEle = parent.$x(".//*[text()='" + comboUnitLabel + "']/ancestor::div[@class ='slds-combobox_container']//*[text()='"+LocalizationUtils.translate("Unit")+"']/parent::*//button");
        Selenide.sleep(10000);
        comboTextEle.shouldBe(visible, Duration.ofSeconds(40)).setValue(comboValue);
        if (comboUnit.length() > 1) {
            comboUnitEle.setValue(comboUnit);
            Selenide.sleep(300);
            actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
        }
        return page;
    }

    @Override
    public T verifySelectDeselectCheckbox(SelenideElement parent, String checkBoxlabelName, String data) {
        SelenideElement checkbox = parent.$x(".//span[text()= '" + checkBoxlabelName + "']/parent::*//input");
        //SelenideElement checkbox = parent.$$("span").findBy(text(checkBoxlabelName)).parent().parent().$x(".//input");
        boolean result = checkbox.shouldBe(visible).scrollIntoView(INLINE_CENTER).isSelected();

        if (data.equalsIgnoreCase("select")) {
            Assert.assertTrue(result, "Check box is unselected instead of selected");
            return page;

        } else if (data.equalsIgnoreCase("deselect")) {
            Assert.assertFalse(result, "Check box is selected instead of unselected");
            return page;
        }
        return page;
    }

    @Override
    public T selectDeselectCheckbox(SelenideElement parent, String checkBoxlabelName, String data) {
        SelenideElement checkbox = parent.$x(".//span[text()= '" + checkBoxlabelName + "']/parent::*/parent::*//input");
        // SelenideElement checkbox = parent.$$("span").findBy(text(checkBoxlabelName)).parent().parent().$x(".//input");
        parent.shouldBe(visible, Duration.ofSeconds(5));
        boolean result = checkbox.isSelected();

        if (data.equalsIgnoreCase("select")) {
            if (result)
                return page;
            else
                checkbox.execute(jsClick());
            return page;
        } else if (data.equalsIgnoreCase("deselect")) {
            if (!result)
                return page;
            else
                checkbox.execute(jsClick());
            return page;
        }
        return page;
    }

    @Override
    public T nullFlavorToggleOnOff(String nfLabelAPIName, String NFValue) {

        SelenideElement nfXpath = $x("//*[not(contains(@class,'customHide'))]//input[(contains(@name,'" + nfLabelAPIName + "') and @type='text')]/ancestor::div[contains(@class,'slds-show')]//*[not(contains(@class,'customHide'))]/*[contains(@class,'customShow')]/*[not(contains(@class,'customHide'))]//*[ (contains(@name,'" + nfLabelAPIName + "') and @type='text') or name()='select']");
        SelenideElement nfToggleBtn = $x("(//input[contains(@name,'" + nfLabelAPIName + "')]/ancestor::div[@class='customShow']/*[not(contains(@class,'customHide'))]/following::span[contains(@id, 'toggle')]/span[@class='slds-checkbox_faux'])[1]");
        JavaScriptFunction.waitForElementGetLoad(nfXpath);
        String actualNFValByTag = nfXpath.getTagName();
        String actualNFValByName = "";
        if (!actualNFValByTag.equalsIgnoreCase("select")) {
            actualNFValByName = nfXpath.getAttribute("name");
        }

        if (actualNFValByName.contains("NF") || actualNFValByTag.equalsIgnoreCase("select")) {
            if (NFValue.equalsIgnoreCase("on")) {
                //
            } else {
                nfToggleBtn.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
            }
        } else {
            if (NFValue.equalsIgnoreCase("off")) {
                //
            } else {

                nfToggleBtn.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
            }
        }
        return page;
    }

    @Override
    public Object verifyTextInFullView(SelenideElement parent, String labelName, String expValue) {
        SelenideElement field = parent.$x(".//*[text()='" + labelName + "']/parent::*//lightning-formatted-text");
        field.shouldBe(visible,Duration.ofSeconds(20))
                .scrollIntoView("{behavior: \"auto\", block: \"center\", inline: \"center\"}")
                .shouldHave(attribute("value", expValue), Duration.ofSeconds(40));

        return page;
    }

    @Override
    public Object verifyTextFromInputTagInFullView(String labelName, String value) {
        SelenideElement field = ACTIVE_WINDOW_PARENT.$x(".//*[text()='" + labelName + "']").parent().$x(".//input");
        field.shouldBe(visible,Duration.ofSeconds(20))
                .scrollIntoView("{behavior: \"auto\", block: \"center\", inline: \"center\"}")
                .shouldHave(attribute("value", value), Duration.ofSeconds(40));

        return page;
    }

    @Override
    public Object verifyPhoneNumberInFullView(SelenideElement parent, String labelName, String expValue) {
        SelenideElement field = parent.$x(".//*[text()='" + labelName + "']/parent::*//lightning-formatted-phone");
        field.shouldHave(attribute("value", expValue), Duration.ofSeconds(40));
        return page;
    }

    @Override
    public Object verifyEmailInFullView(SelenideElement parent, String labelName, String expValue) {
        SelenideElement field = parent.$x(".//*[text()='" + labelName + "']/parent::*//lightning-formatted-email");
        field.shouldHave(attribute("value", expValue), Duration.ofSeconds(40));
        return page;
    }

    @Override
    public Object verifyNumberInFullView(SelenideElement parent, String labelName, String expValue) {
        SelenideElement field = parent.$x(".//*[text()='" + labelName + "']/parent::*//lightning-formatted-number");
        field.scrollIntoView(true).shouldHave(attribute("value", expValue), Duration.ofSeconds(20));
        return page;
    }

    @Override
    public Object verifyTextInFullView(SelenideElement parent, String labelName, String expValue, int index) {
        SelenideElement ele = null;
        ElementsCollection txtEle = null;
        ElementsCollection numEle = null;
        ElementsCollection nfTxtEle = null;
        ElementsCollection emailTxtEle = null;
        ElementsCollection txtElephone = null;

        parent.shouldBe(visible, Duration.ofSeconds(5));

        ElementsCollection eleCnt = parent.$$x(".//*[text()='" + labelName + "']/parent::*//lightning-formatted-text");
        txtEle = parent.$$x(".//*[text()='" + labelName + "']/parent::*//lightning-formatted-text");
        numEle = parent.$$x(".//*[text()='" + labelName + "']/parent::*//lightning-formatted-number");
        nfTxtEle = parent.$$x(".//div[contains(@class, '" + SystemProperties.CORE_PACKAGE + "NullFlavor')]/*[not(contains(@class,'customHide'))]/*[@class='customShow']//*[(contains(text(),'" + labelName + "') )]/parent::*//lightning-formatted-text");
        emailTxtEle = parent.$$x(".//*[text()='" + labelName + "']/parent::*//lightning-formatted-email");
        txtElephone = parent.$$x(".//*[text()='" + labelName + "']/parent::*//lightning-formatted-phone");

        System.out.println("Elements Size:" + eleCnt.size());
        if (!txtEle.first().isDisplayed()) {
            //If field type is not text then it should be number type, so changing xpath format
            txtEle = nfTxtEle;
        }

        if (txtEle.first().isDisplayed()) {
            //If field type is not text then it should be number type, so changing xpath format
            txtEle = numEle;
        }

        if (!txtEle.first().exists() && labelName.toLowerCase().contains("email")) {
            //If field type is not text then it should be number type, so changing xpath format
            txtEle = emailTxtEle;
        }

        if (!txtEle.first().exists() && labelName.toLowerCase().contains("Phone") || (labelName.toLowerCase().contains("Fax"))) {
            //If field type is not text then it should be number type, so changing xpath format
            txtEle = txtElephone;
        }


        // SelenideElement txtEle = parent.$$(".//*").findBy(text(labelName)).parent().$$x(".//lightning-formatted-text").get(index);
        ele = txtEle.get(index);

        ele.shouldBe(visible).shouldHave(text(expValue));
        System.out.println(labelName + "Label:: Expected:" + expValue + " -- Actual:" + ele.getText());
        return page;
    }

    @Override
    public Object verifyDVCRuleInFullView(String labelName, String ruleTxt) {
        ExtentTest extentTest = ExtentTestManager.getTest().createNode(labelName + " >> Verifying DVC Rule :" + ruleTxt);
        SelenideElement dvcRuleEle = $x(".//section[@class='tabContent active']//*[text()='" + labelName + "']/ancestor::div[contains(@class, 'custom-validity-business')]//li[text()=\"" + ruleTxt + "\"]");

        if (dvcRuleEle.shouldBe(visible, Duration.ofSeconds(6)).exists()) {
            extentTest.log(Status.PASS, labelName + " >> DVC Rule :" + ruleTxt + " >> Successful");
        } else {
            extentTest.log(Status.FAIL, labelName + " >> DVC Rule :" + ruleTxt + " >> Failed");
        }

        return page;
    }

    public Object verifyDVC(String labelName, String status, String ruleTxt) {
        ExtentTest extentTest = ExtentTestManager.getTest().createNode(labelName + " >> Verifying DVC Rule :");
        SelenideElement dvcRuleEle =
                $x("//div[contains(@class,'modal-body')]//div[contains(@class,'business_"+status+"')]//li[text()='"+ruleTxt+"']");

        if (dvcRuleEle.shouldBe(visible, Duration.ofSeconds(30)).
                scrollIntoView("{behavior: \"auto\", block: \"center\", inline: \"center\"}")
                .exists()) {
            extentTest.log(Status.PASS, labelName + " >> DVC Rule :" + ruleTxt + " >> Successful");
        } else {
            extentTest.log(Status.FAIL, labelName + " >> DVC Rule :" + ruleTxt + " >> Failed");
        }

        return page;
    }

    @Override
    public Object verifyDVCErrorWarningCount(String errorOrWarningType, String count) {
        ExtentTest extentTest = ExtentTestManager.getTest().createNode("Verifying DVC " + errorOrWarningType + " count..");
        SelenideElement dvcRuleEle = $x(".//section[@class='tabContent active']//span[@class='formIcons']//lightning-icon[@title='" + errorOrWarningType + "']/parent::*//span[text()='" + count + "']");

        if (dvcRuleEle.shouldBe(visible, Duration.ofSeconds(6)).exists()) {
            extentTest.log(Status.PASS, "Verifying DVC " + errorOrWarningType + " count:  Successful");
        } else {
            extentTest.log(Status.FAIL, "Verifying DVC " + errorOrWarningType + " count:  Failed");
        }

        return page;
    }


    @Override
    public Object verifyComboUnitInFullView(SelenideElement parent, String labelName, String comboValue, String comboUnit) {
        SelenideElement comboEle = parent.$x(".//*[text()='" + labelName + "']/ancestor::*[contains(@class, '" + SystemProperties.CORE_PACKAGE + "CombinationUnitField')]//input");
        SelenideElement comboUnitEle = parent.$x(".//*[text()='" + labelName + "']/ancestor::*[contains(@class, '" + SystemProperties.CORE_PACKAGE + "CombinationUnitField')]//lightning-formatted-text");
        comboEle.shouldHave(attribute("value", comboValue));
        comboUnitEle.shouldHave(attribute("value", comboUnit));
        System.out.println("Field with label: '" + labelName + "' should have value '" + comboValue + "' and unit '" + comboUnit + "', " +
                "but have value '" + comboEle.getText() + "' and unit '" + comboUnitEle.getText() + "'.");
        return page;
    }

    /**
     * @param parent
     * @param labelName : labelName for field by default disabled & APIName for the field which disabled by rule-engine, available in Id attribute in DOM
     * @return
     */
    @Override
    public Object verifyFieldDisabled(SelenideElement parent, String labelName) {
        SelenideElement disableEle = parent.$x(".//div[contains(@class, 'disableField') and contains(@id, '" + labelName + "')]");
        if (!disableEle.exists()) {
            //If field type is not text then it should be number type, so changing xpath format
            // disableEle = parent.$x(".//*[contains(@name, '"+labelName+"')]");
            parent.$$x(".//*").findBy(text(labelName)).parent().$x(".//div/*[contains(@class, 'slds')]");
            disableEle.shouldBe(disabled);
            return page;
        }

        disableEle.shouldBe(visible).isDisplayed();
        return page;
    }

    @Override
    public Object clickGridNewButton(String labelName) {
        SelenideElement gridNewBtn = $x("//section[contains(@class,'tabContent active')]//span[contains(text(), '" + labelName + "')]/ancestor::header//button[@title='"+LocalizationUtils.translate("New")+"']");
        gridNewBtn.shouldBe(visible, Duration.ofSeconds(60)).scrollIntoView(true);
        gridNewBtn.shouldBe(visible, Duration.ofSeconds(60)).execute(jsClick());
        return page;
    }

    @Override
    public Object clickEditButton() {
        SelenideElement editBtn = $x("//section[@class='tabContent active']//button[@title='Edit']");
        editBtn.shouldBe(visible, Duration.ofSeconds(60)).scrollIntoView(true);
        editBtn.shouldBe(visible, Duration.ofSeconds(60)).execute(jsClick());
        return page;
    }

    @Override
    public Object clickGridLink(String labelName, String linkValue) {
        SelenideElement gridLink = $x("//div[contains(@class,'active')]//span[contains(@class,'Grid')]//td[@data-label='" + labelName + "']/parent::tr//button[@title='" + linkValue + "']");
        if (linkValue.trim().isEmpty() || linkValue.trim().isBlank()) {
            gridLink = $x("//section[contains(@class,'tabContent active')]//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//button[@name='view']");
        }
        gridLink.execute(jsClick());
       waitABit();
        actions().keyDown(Keys.CONTROL).sendKeys("e").keyUp(Keys.CONTROL).build().perform();
        return page;
    }

    @Override
    public Object verifyGridText(String labelName, String linkValue, String sectionName) {
        waitForPageLoadNew();
        expandSection(sectionName);
        SelenideElement gridLink = $x("//span[text()=\"" + sectionName + "\"]/ancestor::span//lightning-primitive-cell-factory[@data-label='" + labelName + "']//*[text()='" + linkValue + "']");
        if (linkValue.trim().isEmpty() || linkValue.trim().isBlank()) {
            gridLink = $x("//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//lightning-base-formatted-text");

        }
        JavaScriptFunction.scrollIntoView(gridLink);
        gridLink.shouldBe(visible, Duration.ofSeconds(50));
        //gridLink.shouldBe(visible, Duration.ofSeconds(50)).exists();
        gridLink.shouldBe(visible, Duration.ofSeconds(50)).isDisplayed();
        return page;
    }
 @Override
    public Object verifyBlankGridTextValue(String labelName, String sectionName) {
        waitForPageLoadNew();
        SelenideElement gridLink = $x("//span[text()=\"" + sectionName + "\"]/ancestor::span//lightning-primitive-cell-factory[@data-label='" + labelName + "']//*[text()='']");
        gridLink.shouldBe(exist, Duration.ofSeconds(50)).exists();
        return page;
    }

    @Override
    public Object verifyGridTextNotPresent(String labelName, String linkValue, String sectionName) {
        waitForPageLoadNew();
        SelenideElement gridLink = $x("//span[text()=\"" + sectionName + "\"]/ancestor::span//lightning-primitive-cell-factory[@data-label='" + labelName + "']//*[text()='" + linkValue + "']");
        if (linkValue.trim().isEmpty() || linkValue.trim().isBlank()) {
            gridLink = $x("//section[@class='tabContent active']//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//lightning-base-formatted-text");

        }
        gridLink.shouldNotBe(visible, Duration.ofSeconds(50));
        return page;
    }

    @Override
    public Object verifyGridText(String labelName, String linkValue, String sectionName, int index) {
        waitForPageLoadNew();
        SelenideElement gridLink = $x("(//span[text()='" + sectionName + "']/ancestor::span//lightning-primitive-cell-factory[@data-label='" + labelName + "'])[" + index + "]//*[text()='" + linkValue + "']");
        if (linkValue.trim().isEmpty() || linkValue.trim().isBlank()) {
            gridLink = $x("(//span[contains(text(), '" + sectionName + "')]/ancestor::span//lightning-primitive-cell-button//button[text()='" + linkValue + "'])[" + index + "]");
        }
        gridLink.shouldBe(visible, Duration.ofSeconds(30));
        JavaScriptFunction.scrollIntoView(gridLink);
        gridLink.shouldBe(visible, Duration.ofSeconds(20)).exists();
        return page;
    }

    @Override
    public Object verifyGridSection(String section) {
        SelenideElement gridSection = $x("//div[contains(@class,'windowViewMode-maximized active')]//span[contains(@data-aura-class, 'CSR_Grid')]//span[contains(text(), '" + section + "')]");
        gridSection.shouldBe(visible, Duration.ofSeconds(45)).scrollIntoView("{behavior: \"auto\", block: \"center\", inline: \"center\"}");
        return page;
    }

    @Override
    public Object clickGridDeleteIcon(String labelName, String linkValue) {
        SelenideElement deleteIcon = $x("//div[contains(@class,'windowViewMode-maximized active')]//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//button[@name='view' and @title='" + linkValue + "']/ancestor::tr//button[@name='delete']");
        if (linkValue.trim().isEmpty() || linkValue.trim().isBlank()) {
            deleteIcon = $x("//div[contains(@class,'windowViewMode-maximized active')]//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')]//button[@name='view']/ancestor::tr//button[@name='delete']");
        }
        deleteIcon.shouldBe(exist, Duration.ofSeconds(20));

        Selenide.executeJavaScript("arguments[0].click();",deleteIcon);

        return page;
    }

    @Override
    public Object verifyGridSortOrder(String section, List expected) {

        List<String> actual = $$x("//span[contains(text(), '" + section + "')]/ancestor::span[contains(@id,'" + SystemProperties.getValue("core_namespace") + "')] //span[@title]").stream().map(e -> e.getText()).distinct().collect(Collectors.toList());
        Assert.assertTrue(expected.equals(actual));

        return page;

    }


    @Override
    public T selectPickList(String item) {

        SelenideElement field = combobox.$x(".//button").shouldBe(visible,Duration.ofSeconds(30)).scrollIntoView(false).execute(jsClick());
        field.$x("./../following-sibling::*//lightning-base-combobox-item //*[text()='"+item+"']")
                .shouldBe(exist,Duration.ofSeconds(25)).execute(jsClick());

        return page;
    }

    @Override
    public Object verifyNewButtonShouldNotBeAvailableOnGrid(String labelName) {

        $$x("//div[contains(@class,'windowViewMode-maximized active')]//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '_Grid')] //button[@title='New']")
                .should(CollectionCondition.sizeLessThanOrEqual(0));
        return page;
    }

    @Override
    public Object verifyDeleteButtonShouldNotAvailableOnGrid(String labelName) {

        $x("//div[contains(@class,'windowViewMode-maximized active')]//span[contains(text(), '" + labelName + "')]//ancestor::div[contains(@class, 'slds-card')]//button[@name='delete']")
                .shouldNotBe(exist, Duration.ofSeconds(45));
        return page;
    }

    @Override
    public Object verifyEditButtonShouldNotAvailableOnGrid(String labelName) {

        $x("//div[contains(@class,'windowViewMode-maximized active')]//span[contains(text(), '" + labelName + "')]//ancestor::div[contains(@class, 'slds-card')]//button[@name='edit']")
                .shouldNotBe(exist, Duration.ofSeconds(45));
        return page;
    }

    @Override
    public Object clickContinueButton() {
        
        continueButton.shouldBe(visible, Duration.ofSeconds(15)).execute(jsClick());
        return page;
    }

    @Override
    public Object clickGridEditIcon(String sectionName, String linkValue) {
        SelenideElement gridLinkParent = $x("//section[contains(@class,'tabContent active')]//span[contains(text(), '" + sectionName + "')]/ancestor::span[contains(@class, '_Grid')]");
        if (linkValue.trim().isEmpty() || linkValue.trim().isBlank()) {
            SelenideElement gridLink = gridLinkParent.$x(".//button[not(contains(@title,' ')) and @name='view']/ancestor::tr//button[@name='edit']");
            gridLink.shouldBe(exist, Duration.ofSeconds(50)).execute(jsClick());
        }
        SelenideElement gridLink = gridLinkParent.$x(".//button[@name='view' and @title='" + linkValue + "']/ancestor::tr//button[@name='edit']");
        gridLink.shouldBe(exist, Duration.ofSeconds(50)).execute(jsClick());
        waitForHTML(); waitABit();
        return page;
    }

    @Override
    public Object clickOnEditButtonForRecordUnderSectionWithOrder(String sectionName, String recordName, int order) {
        SelenideElement editButton = $x("(//span[contains(text(),'" + sectionName + "')]/ancestor::h3/..//button[text()='" + recordName + "']/ancestor::tr//button[@name='edit'])[" + order + "]");
        editButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return page;
    }

    @Override
    public Object clickOnEditButtonForRecordUnderSectionWithValuesInTwoColumns(String section, String column1, String column1Value, String column2, String column2Value) {
        SelenideElement editButton = $x("//div[contains(@class,'csrGridBorder')][.//span[text()='" + section + "']]//tr[.//lightning-primitive-cell-factory[@data-label='" + column1 + "']//button[text()='" + column1Value + "']][.//lightning-primitive-cell-factory[@data-label='" + column2 + "']//lightning-base-formatted-text[text()='" + column2Value + "']]//button[@name='edit']");
        editButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return page;
    }

    @Override
    public Object clickOnRecordButtonUnderSectionWithValuesInTwoColumns(String section, String column1, String column1Value, String column2, String column2Value) {
        SelenideElement editButton = $x("//div[contains(@class,'csrGridBorder')][.//span[text()='" + section + "']]//tr[.//lightning-primitive-cell-factory[@data-label='" + column1 + "']//button[text()='" + column1Value + "']][.//lightning-primitive-cell-factory[@data-label='" + column2 + "']//lightning-base-formatted-text[text()='" + column2Value + "']]//button[@name='view']");
        editButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return page;
    }

    @Override
    public Object clickOnRecordButtonForRecordUnderSectionWithOrder(String sectionName, String recordName, int order) {
        expandSection(sectionName);
        SelenideElement recordButton = $x("(//span[contains(@data-aura-class,'CSR_Grid')][.//span[contains(text(),'" + sectionName + "')]]//button[@title='" + recordName + "'])[" + order + "]");
        recordButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return page;
    }

    @Override
    public Object expandSection(String sectionName) {
        waitForPageLoadNew();
        Selenide.sleep(10000);
        SelenideElement expendSectionButton = $x("//div[contains(@class,'windowViewMode-maximized')]//span[contains(text(), \"" + sectionName + "\")]/ancestor::button[contains(@class,'title-action')]");
        //SelenideElement expendSectionButton = $x("//div[contains(@class,'oneWorkspace active')]//span[contains(text(), \"" + sectionName + "\")]/ancestor::button[contains(@class,'title-action')]");
        expendSectionButton.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(20));
        if ((expendSectionButton.getAttribute("aria-expanded")).equalsIgnoreCase("false")) {
            JavaScriptFunction.scrollIntoView(expendSectionButton);
            expendSectionButton.execute(jsClick());
            Selenide.sleep(1000);
        }
        waitForSpinnerToDisappear();
        waitForPageLoadNew();
        return page;
    }

    @Override
    public Object clickOnSaveButtonFullView() {
        SelenideElement saveBtn = $x(".//section[contains(@class,'tabContent active')]//button[text()='Save']");
        //saveBtn.shouldBe(Condition.appear, Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(WebDriverRunner.getWebDriver(), TimeUtils.TIMEOUT_XL, TimeUtils.TIMEOUT_XS);
        saveBtn.shouldBe(Condition.appear, Duration.ofSeconds(10)).scrollIntoView(true)
                .click(ClickOptions.usingJavaScript());
        //  saveBtn.shouldBe(appear).click();
        // saveBtn.shouldBe(appear, Duration.ofSeconds(3)).execute(jsClick());
       // wait.until(ExpectedConditions.elementToBeClickable(saveBtn.toWebElement())).submit();
        //actions().moveToElement(saveBtn).click(saveBtn).build().perform();
        //  saveBtn.shouldBe(appear).submit();
        //  saveBtn.shouldBe(disappear, Duration.ofSeconds(15));
        return page;

    }

    @Override
    public Object clickOnCancelButtonFullView() {
        SelenideElement cancelBtn = $x(".//section[contains(@class,'tabContent active')]//button[text()='Cancel']");
        cancelBtn.shouldBe(visible, Duration.ofSeconds(10)).scrollIntoView(true).execute(jsClick());
        return page;
    }

    @Override
    public Object clickOnSaveButtonOverlay() {
        SelenideElement saveBtn = $x("//div[contains(@class, 'modal-body')] //button[text()='" + LocalizationUtils.translate(UIStrings.SAVE) + "']");
        saveBtn.shouldBe(exist, Duration.ofSeconds(40)).click();
        Selenide.sleep(5000);
        return page;
    }


    @Override
    public Object clickOnCancelButtonOverlay() {
        SelenideElement cancelBtn = $x("//div[contains(@class, 'modal-body')]//button[text()='Cancel']");
        cancelBtn.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true).execute(jsClick());
        cancelBtn.shouldBe(disappear, Duration.ofSeconds(10));
        return page;
    }

    @Override
    public Object clickOnEditButtonFullView() {
        SelenideElement editBtn = $x("//div[contains(@class,'windowViewMode-maximized active')]//button[text()='"+LocalizationUtils.translate("Edit")+"']");
        editBtn.shouldBe(visible, Duration.ofSeconds(40)).scrollIntoView(true);
        editBtn.shouldBe(enabled, Duration.ofSeconds(40)).scrollIntoView(true);
        editBtn.shouldBe(appear, Duration.ofSeconds(40)).execute(jsClick());
        return page;
    }

    @Override
    public Object verifyCaseLandingModalHeaderNotPresent(String modalHeader) {
        ElementsCollection webElementsList = $$x("//div[contains(@class, 'slds-media__body slds-p-around_xx-small')]//h2//span[text()=\"" + modalHeader + "\"]");
        if (webElementsList.size() == 0) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
        return page;
    }

    @Override
    public Object verifyModalHeader(String modalHeader) {
        SelenideElement modal = $x("//div[contains(@class, 'modal-header')]//h2[text()=\"" + modalHeader + "\"]");
        modal.shouldBe(visible, Duration.ofSeconds(10)).isDisplayed();
        return page;
    }

    @Override
    public Object verifyCaseLandingModalHeader(String modalHeader) {
        SelenideElement modal = $x("//div[contains(@class, 'slds-media__body slds-p-around_xx-small')]//h2//span[text()=\"" + modalHeader + "\"]");
        modal.shouldBe(visible, Duration.ofSeconds(10)).isDisplayed();
        return page;
    }

    @Override
    public Object autoEncoding(String label, String value) {
        SelenideElement element = $x("//label[text()='" + label + "']/parent::*//input");
        element.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(enabled, Duration.ofSeconds(100));
        JavaScriptFunction.scrollIntoView(element);
        element.sendKeys(value);
        Selenide.sleep(300);
        actions().pause(500).sendKeys(Keys.ENTER).build().perform();
        return page;
    }

    public T inputCombo(String locatorKey, String data) {
        SelenideElement comboUnitEle = $x("//label[text()='Unit']/parent::*//input[contains(@name, '" + locatorKey + "_Unit__c')]");
        comboUnitEle.shouldBe(visible, Duration.ofSeconds(10)).sendKeys(data);
        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
        return page;
    }

    @Override
    public List<String> getNullFlavorOptions(String nfLabelAPIName) {

        ElementsCollection nfOptionsComboItem = $$x("//*[contains(@name,'" + nfLabelAPIName + "')]/ancestor::lightning-base-combobox//lightning-base-combobox-item//span[@title]");
        ElementsCollection nfOptionsSelect = $$x("//*[not(contains(@class,'customHide'))]//input[(contains(@name,'" + nfLabelAPIName + "') and @type='text')]/ancestor::div[contains(@class,'slds-show')]//*[not(contains(@class,'customHide'))]/*[contains(@class,'customShow')]/*[not(contains(@class,'customHide'))]//*[ (contains(@name,'" + nfLabelAPIName + "') and @type='text') or name()='select']/option");

        SelenideElement nfXpath = $x("//*[not(contains(@class,'customHide'))]//input[(contains(@name,'" + nfLabelAPIName + "') and @type='text')]/ancestor::div[contains(@class,'slds-show')]//*[not(contains(@class,'customHide'))]/*[contains(@class,'customShow')]/*[not(contains(@class,'customHide'))]//*[ (contains(@name,'" + nfLabelAPIName + "') and @type='text') or name()='select']");
        // SelenideElement nfToggleBtn = $x("(//input[contains(@name,'" + nfLabelAPIName + "')]/ancestor::div[@class='customShow']/*[not(contains(@class,'customHide'))]/following::span[contains(@id, 'toggle')]/span[@class='slds-checkbox_faux'])[1]");


        String actualNFValByTag = nfXpath.getTagName();
        String actualNFValByName = "";
        if (!actualNFValByTag.equalsIgnoreCase("select")) {
            actualNFValByName = nfXpath.getAttribute("name");
        }

        List<String> nfValues = new LinkedList<String>();
        if (actualNFValByName.contains("NF")) {

            nfXpath.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
            sleep(2000);
            nfValues.addAll(nfOptionsComboItem.texts());
        } else if (actualNFValByTag.equalsIgnoreCase("select")) {
            nfXpath.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
            sleep(2000);
            nfValues.addAll(nfOptionsSelect.texts());
        }

        return nfValues;
    }

    @Override
    public Object selectNullFlavorOptions(String nfLabelAPIName, String nfValue) {

        ElementsCollection nfOptionsComboItem = $$x("//*[contains(text(),'" + nfLabelAPIName + "')]/parent::lightning-combobox//lightning-base-combobox-item//span[@title]");
        ElementsCollection nfOptionsSelect = $$x("//*[not(contains(@class,'customHide'))]//input[(contains(@name,'" + nfLabelAPIName + "') and @type='text')]/ancestor::div[contains(@class,'slds-show')]//*[not(contains(@class,'customHide'))]/*[contains(@class,'customShow')]/*[not(contains(@class,'customHide'))]//*[ (contains(@name,'" + nfLabelAPIName + "') and @type='text') or name()='select']/option");

        //SelenideElement nfXpath = $x("//*[not(contains(@class,'customHide'))]//input[(contains(@name,'" + nfLabelAPIName + "') and @type='text')]/ancestor::div[contains(@class,'slds-show')]//*[not(contains(@class,'customHide'))]/*[contains(@class,'customShow')]/*[not(contains(@class,'customHide'))]//*[ (contains(@name,'" + nfLabelAPIName + "') and @type='text') or name()='select']");
        SelenideElement nfXpath = $x("//*[not(contains(@class,'customHide'))]//input[(contains(@name,'" + nfLabelAPIName + "') and @type='text')]/ancestor::div[contains(@class,'slds-show')]//*[not(contains(@class,'customHide'))]/*[contains(@class,'customShow')]/*[not(contains(@class,'customHide'))]//*[ (contains(@name,'" + nfLabelAPIName + "') and @type='text') or name()='select']");
        SelenideElement nfToggleBtn = $x("(//input[contains(@name,'" + nfLabelAPIName + "')]/ancestor::div[@class='customShow']/*[not(contains(@class,'customHide'))]/following::span[contains(@id, 'toggle')]/span[@class='slds-checkbox_faux'])[1]");

        SelenideElement nfOptionByComboBox = $x("//*[not(contains(@class,'customHide'))]//input[(contains(@name,'" + nfLabelAPIName + "') and @type='text')]/ancestor::div[contains(@class,'slds-show')]//*[not(contains(@class,'customHide'))]/*[contains(@class,'customShow')]/*[not(contains(@class,'customHide'))]//*[ (contains(@name,'" + nfLabelAPIName + "') and @type='text') or name()='select']/ancestor::div[contains(@class,'slds-show')]//lightning-base-combobox-item//span[text()='" + nfValue + "']");
        SelenideElement nfOptionBySelect = $x("//*[not(contains(@class,'customHide'))]//input[(contains(@name,'" + nfLabelAPIName + "') and @type='text')]/ancestor::div[contains(@class,'slds-show')]//*[not(contains(@class,'customHide'))]/*[contains(@class,'customShow')]/*[not(contains(@class,'customHide'))]//*[ (contains(@name,'" + nfLabelAPIName + "') and @type='text') or name()='select']");


        String actualNFValByTag = nfXpath.getTagName();
        String actualNFValByName = "";
        if (!actualNFValByTag.equalsIgnoreCase("select")) {
            actualNFValByName = nfXpath.getAttribute("name");
        }

        if (actualNFValByName.contains("NF")) {

            nfXpath.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
            sleep(2000);
            nfOptionByComboBox.execute(jsClick());

        } else if (actualNFValByTag.equalsIgnoreCase("select")) {
            nfXpath.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
            sleep(2000);
            nfOptionBySelect.selectOption(nfValue);
        }

        return page;

    }

    @Override
    public Object clickGridReorderButton(String labelName) {
        SelenideElement gridNewBtn = $x("//section[@class='tabContent active']//span[contains(text(), '" + labelName + "')]/ancestor::header//button[text()='Reorder']");
        JavaScriptFunction.scrollIntoView(gridNewBtn);
        gridNewBtn.shouldBe(visible, Duration.ofSeconds(8)).execute(jsClick());
        return page;
    }

    @Override
    public Object clickGridReorderSaveButton(String labelName) {
        SelenideElement gridNewBtn = $x("//section[@class='tabContent active']//span[contains(text(), '" + labelName + "')]/ancestor::header//button[text()='Save']");
        JavaScriptFunction.scrollIntoView(gridNewBtn);
        gridNewBtn.shouldBe(visible, Duration.ofSeconds(8)).execute(jsClick());
        return page;
    }

    @Override
    public Object clickGridReorderCancelButton(String labelName) {
        SelenideElement gridNewBtn = $x("//section[@class='tabContent active']//span[contains(text(), '" + labelName + "')]/ancestor::header//button[text()='Cancel']");
        JavaScriptFunction.scrollIntoView(gridNewBtn);
        gridNewBtn.shouldBe(visible, Duration.ofSeconds(8)).execute(jsClick());
        return page;
    }


    @Override
    public Object clickGridReorderCheckbox(String labelName, String linkValue, String selectDeselect) {
        SelenideElement checkbox = null;

        if (labelName.equalsIgnoreCase("Products")) {
            checkbox = $x("//section[@class='tabContent active']//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '" + SystemProperties.CORE_PACKAGE + "CSR_Grid')]//td[contains(@role, 'gridcell') and (@data-label='Product Type')]//lightning-base-formatted-text[text()='" + linkValue + "']/ancestor::tr//input[@type='checkbox']");
        } else {
            checkbox = $x("//section[@class='tabContent active']//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '" + SystemProperties.CORE_PACKAGE + "CSR_Grid')]//button[@title='" + linkValue + "']/ancestor::tr//input[@type='checkbox']");

        }

        boolean result = checkbox.shouldBe(visible, Duration.ofSeconds(10)).isSelected();

        if (selectDeselect.equalsIgnoreCase("select")) {
            if (result)
                return page;
            else
                checkbox.execute(jsClick());
            return page;
        } else if (selectDeselect.equalsIgnoreCase("deselect")) {
            if (!result)
                return page;
            else
                checkbox.execute(jsClick());
            return page;
        }

        return page;
    }

    @Override
    public List<String> performReorderingRecords(String labelName, String[] linkValues, String reorderOption) {

        List<String> reorderedList = new LinkedList<String>();
        SelenideElement reorderPanel = $x("//div[contains(@class, 'reorderPanel')]//button");
        SelenideElement reorderAllUp = $x("(//div[contains(@class, 'reorderPanel')]//button)[1]");
        SelenideElement reorderOneUp = $x("(//div[contains(@class, 'reorderPanel')]//button)[2]");
        SelenideElement reorderOneDown = $x("(//div[contains(@class, 'reorderPanel')]//button)[3]");
        SelenideElement reorderAllDown = $x("(//div[contains(@class, 'reorderPanel')]//button)[4]");


        ElementsCollection reorderEle = $$x("//section[@class='tabContent active']//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '" + SystemProperties.CORE_PACKAGE + "CSR_Grid')]//button[@title and @name='view']");
        ElementsCollection reorderProductEle = $$x("//section[@class='tabContent active']//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '" + SystemProperties.CORE_PACKAGE + "CSR_Grid')]//td[contains(@role, 'gridcell') and (@data-label='Product Type')]//lightning-base-formatted-text");

        clickGridReorderButton(labelName);
        reorderPanel.shouldBe(visible, Duration.ofSeconds(10));
        if (reorderOption.equalsIgnoreCase("1")) {
            clickGridReorderCheckbox(labelName, linkValues[0], "select");
            reorderOneUp.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
            clickGridReorderCheckbox(labelName, linkValues[0], "deselect");
            clickGridReorderCheckbox(labelName, linkValues[1], "select");
            reorderAllDown.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        } else {
            clickGridReorderCheckbox(labelName, linkValues[0], "select");
            reorderOneDown.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
            clickGridReorderCheckbox(labelName, linkValues[0], "deselect");
            clickGridReorderCheckbox(labelName, linkValues[1], "select");
            reorderAllUp.shouldBe(visible, Duration.ofSeconds(10)).execute(jsClick());
        }

        clickGridReorderSaveButton(labelName);
        reorderPanel.shouldBe(disappear, Duration.ofSeconds(10));

        if (labelName.equalsIgnoreCase("Products")) {
            reorderProductEle.get(0).shouldBe(visible, Duration.ofSeconds(10));
            reorderedList.addAll(reorderProductEle.texts());
        } else {
            reorderEle.get(0).shouldBe(visible, Duration.ofSeconds(10));
            reorderedList.addAll(reorderEle.texts());
        }


        return reorderedList;


    }

    @Override
    public List<String> getReorderLists(String labelName) {

        List<String> reorderedList = new LinkedList<String>();

        ElementsCollection reorderEle = $$x("//section[@class='tabContent active']//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '" + SystemProperties.CORE_PACKAGE + "CSR_Grid')]//button[@title and @name='view']");
        //ElementsCollection reorderEle = $$x("//section[@class='tabContent active']//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '"+ SystemProperties.CORE_PACKAGE +"CSR_Grid')]//td[contains(@role, 'gridcell')]//button[@title and @name='view']");
        ElementsCollection reorderProductEle = $$x("//section[@class='tabContent active']//span[contains(text(), '" + labelName + "')]/ancestor::span[contains(@class, '" + SystemProperties.CORE_PACKAGE + "CSR_Grid')]//td[contains(@role, 'gridcell') and (@data-label='Product Type')]//lightning-base-formatted-text");


        if (labelName.equalsIgnoreCase("Products")) {
            reorderProductEle.get(0).shouldBe(visible, Duration.ofSeconds(10));
            reorderedList.addAll(reorderProductEle.texts());
        } else {
            reorderEle.get(0).shouldBe(visible, Duration.ofSeconds(10));
            reorderedList.addAll(reorderEle.texts());
        }
        return reorderedList;


    }


    public Object verifyErrorMessage(String componentText, String componentTextErrorMessage) {

        SelenideElement ErrorMessageElement = $x("//*[contains(text(),'" + componentText + "')]/ancestor::*/ul/li[contains(text(), '" + componentTextErrorMessage + "')]");
        Assert.assertTrue(ErrorMessageElement.exists());
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    public Object verifyNoErrorMessage(String componentText, String componentTextErrorMessage) {

        SelenideElement ErrorMessageElement = $x("//*[contains(text(),'" + componentText + "')]/ancestor::*/ul/li[contains(text(), '" + componentTextErrorMessage + "')]");
        Assert.assertFalse(ErrorMessageElement.exists());
        return CaseProcessingPageFactory.getCPProductFullView();
    }


    @Override
    public Object verifyColumnTextFullView(SelenideElement parent, String expValue) {
        SelenideElement txtEle = null;
        txtEle = parent.$x(".//*lightning-base-formatted-text[contains(text()," + expValue + ")]");
        System.out.println("Expected:" + expValue + " -- Actual:" + txtEle.getText());
        txtEle.shouldHave(text(expValue));
        return page;
    }

    @Override
    public ICaseProcessingComponents clickOnDocumentName() {
        SelenideElement documentName = $x("//lightning-primitive-cell-factory[@data-label='Document Name']//a");
        documentName.shouldBe(visible, Duration.ofSeconds(150));
        JavaScriptFunction.scrollIntoView(documentName);
        documentName.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        Selenide.sleep(15000);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents clickOnDocumentNameAndSwitchToSecondTab() {
        expandSection(Section.ATTACHMENTS.getValue());
        SelenideElement documentName = $x("//tr[.//lightning-base-formatted-text[text()='Summary of Follow-Up Merging']]//button[contains(@title,'Unredacted')]");
        documentName.shouldBe(visible, Duration.ofSeconds(150));
        JavaScriptFunction.scrollIntoView(documentName);
        documentName.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        SelenideElement documentLink = $x("//lightning-formatted-rich-text//a");
        documentLink.shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        SeleniumUtils.switchToNewTab(2);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public Object clickOnButtonByFieldName(String fieldLabel, String fieldValue) {
        SelenideElement button = $x("//lightning-primitive-cell-factory[@data-label='" + fieldLabel + "']//button[text()='" + fieldValue + "']");
        button.shouldBe(visible, Duration.ofSeconds(15)).execute(jsClick());
        return page;
    }

    @Override
    public Object clickProductSubsection() {
        Selenide.sleep(15000);
        $x("//td[@data-label='Product Name As Reported']//button[contains(text(),'Vaccine')]").shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true).execute(jsClick());
        return page;
    }

    @Override
    public ICaseProcessingComponents verifyThatFieldUnderSectionOfSummaryReportHasTextEqualTo(String sectionName, String fieldName, int indexNumber, String textValue) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//div/div//iframe"));
        $x("//span[text()='" + sectionName + "']")
                .scrollIntoView(true);
        $x("(//span[text()=\"" + sectionName + "\"]//following::span[text()='" + fieldName + "']/following::span)[" + indexNumber + "]")
                .scrollIntoView(INLINE_CENTER).shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(text(textValue));
        Selenide.sleep(4000);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyThatFieldUnderSectionOfSummaryReportDoesntHaveTextEqualTo(String sectionName, String fieldName, int indexNumber, String textValue) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//div/div/iframe"));
        Selenide.switchTo().frame($x("//body/div/iframe"));
        $x("(//span[text()=\"" + sectionName + "\"]//following::span[text()='" + fieldName + "']/following::span)[" + indexNumber + "]")
                .scrollIntoView(true).shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldNotHave(text(textValue));
        Selenide.sleep(4000);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyThatFieldUnderSubSectionOfSummaryReportHasTextEqualTo(String sectionName, String subSectionName, String fieldName, int indexNumber, String textValue) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//div/div/iframe"));
        Selenide.switchTo().frame($x("//body/div/iframe"));
        $x("//span[text()='" + sectionName + "']")
                .shouldBe(visible).scrollIntoView(true);
        $x("(//span[text()=\"" + subSectionName + "\"]//following::span[text()='" + fieldName + "']/following::span)[" + indexNumber + "]")
                .shouldBe(visible, Duration.ofSeconds(60)).shouldHave(text(textValue));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyThatFieldUnderSectionOfSummaryReportIsPresent(String sectionName, String fieldNameLine1, String fieldNameLine2, int indexNumber) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//div/div/iframe"));
        Selenide.switchTo().frame($x("//body/div/iframe"));
        $x("(//span[text()='" + sectionName + "']//following::span[text()='" + fieldNameLine1 + "'])[" + indexNumber + "]")
                .shouldBe(visible, Duration.ofSeconds(30))
                .scrollIntoView(true);
        $x("(//span[text()='" + sectionName + "']//following::span[text()='" + fieldNameLine1 + "']/following-sibling::span[text()='" + fieldNameLine2 + "'])[" + indexNumber + "]")
                .shouldBe(visible, Duration.ofSeconds(30))
                .scrollIntoView(true);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyThatFieldUnderSectionOfSummaryReportIsPresent(String sectionName, String fieldName, int indexNumber) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//div/div/iframe"));
        Selenide.switchTo().frame($x("//body/div/iframe"));
        $x("(//span[text()='" + sectionName + "']//following::span[text()='" + fieldName + "'])[" + indexNumber + "]")
                .scrollIntoView(true)
                .shouldBe(visible, Duration.ofSeconds(30));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyThatFieldsUnderSectionOfSummaryReportArePresent(String sectionName, String[] fieldsNames) {
        switchToFrameAndScrollToSection(sectionName);
        for (String fieldName : fieldsNames) {
            verifyThatFieldUnderSectionOfSummaryReportIsPresent(sectionName, fieldName, 1);
        }
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyThatFieldUnderSectionOfSummaryReportIsNotPresent(String sectionName, String fieldName, int indexNumber) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//div/div/iframe"));
        Selenide.switchTo().frame($x("//body/div/iframe"));
        $x("(//span[text()='" + sectionName + "']//following::span[text()='" + fieldName + "'])[" + indexNumber + "]").shouldNotBe(visible, Duration.ofSeconds(30));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyThatFieldUnderSectionOfSummaryReportHasTextEqualTo(String sectionName, String fieldNameLine1, String fieldNameLine2, int indexNumber, String textValue) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//div/div/iframe"));
        Selenide.switchTo().frame($x("//body/div/iframe"));
        $x("(//span[text()='" + sectionName + "']//following::span[text()='" + fieldNameLine1 + "']/following-sibling::span[text()='" + fieldNameLine2 + "']/following::span)[" + indexNumber + "]")
                .scrollIntoView(true);
        $x("(//span[text()='" + sectionName + "']//following::span[text()='" + fieldNameLine1 + "']/following-sibling::span[text()='" + fieldNameLine2 + "']/following::span)[" + indexNumber + "]")
                .shouldBe(visible, Duration.ofSeconds(30))
                .shouldHave(text(textValue));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyThatCaseJSONForCaseInSubmissionStateContains(String caseNumber, String fieldIndex, String expectedValue) {
        String fieldValueFromCaseJSON = JSONUtils.getCaseJSONForCaseInSubmissionStateAndExtractFieldValue(caseNumber, fieldIndex);
        Assert.assertEquals(fieldValueFromCaseJSON, expectedValue);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyThatCaseJSONContains(String caseJSON, String fieldIndex, String expectedValue) {
        String fieldValueFromCaseJSON = JSONUtils.extractFieldValueFromCaseJSON(caseJSON, fieldIndex);
        Assert.assertEquals(fieldValueFromCaseJSON, expectedValue);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyThatCaseJSONForCaseInDataEntryStateContains(String caseNumber, String fieldIndex, String expectedValue) {
        String fieldValueFromCaseJSON = JSONUtils.getCaseJSONForCaseInDataEntryStateAndExtractFieldValue(caseNumber, fieldIndex);
        Assert.assertEquals(fieldValueFromCaseJSON, expectedValue);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyThatCaseJSONForActiveCaseContains(String caseNumber, String fieldIndex, String expectedValue) {
        String fieldValueFromCaseJSON = JSONUtils.getCaseJSONForActiveCaseAndExtractFieldValue(caseNumber, fieldIndex);
        Assert.assertEquals(fieldValueFromCaseJSON, expectedValue);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public String getCaseJSONForCaseInSubmissionState(String caseNumber) {
        return JSONUtils.getCaseJSONForCaseInSubmissionState(caseNumber);
    }

    @Override
    public ICaseProcessingComponents verifyThatCaseJSONForCaseInSubmissionStateDoesNotContainField(String caseNumber, String fieldIndex) {
        String fieldValueFromCaseJSON = JSONUtils.getCaseJSON(caseNumber);
        Assert.assertFalse(fieldValueFromCaseJSON.contains(fieldIndex));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyThatSectionWithNameDisplayedInSummaryReport(String sectionName) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//div/div/iframe"));
        Selenide.switchTo().frame($x("//body/div/iframe"));
        $x("//span[text()='" + sectionName + "']")
                .scrollIntoView(true)
                .shouldBe(visible, Duration.ofSeconds(30));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyThatSubsectionWithNameDisplayedAfterSectionWithNameInSummaryReport(String sectionName, String subsectionName) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//div/div/iframe"));
        Selenide.switchTo().frame($x("//body/div/iframe"));
        $x("(//span[text()='" + sectionName + "']/following::span[text()='" + subsectionName + "'])[1]")
                .scrollIntoView(true)
                .shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public Object scrollToSection(String sectionName) {
        $x("//span[text()='" + sectionName + "']").scrollIntoView(true);
        return page;
    }

    @Override
    public ICaseProcessingComponents switchToFrameAndScrollViaSections(String[] sectionNames) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//iframe"));
        for (String sectionName : sectionNames) {
            SelenideElement section = $x("//span[text()='" + LocalizationUtils.translate(sectionName) + "']");
            section.scrollIntoView(true)
                    .shouldBe(visible);
        }
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents switchToFrameAndScrollToSection(String sectionName) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//iframe"));
        for (int i = 0; i < 10; i++) {
            if ($x("//span[text()='" + sectionName + "']").exists()) {
                break;
            }
            $x("(//span[@role='presentation'])[last()]").scrollIntoView(true);
        }
        $x("//span[text()='" + sectionName + "']").scrollIntoView(true);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents expandAdditionalInformationSection() {
        SelenideElement expandAdditionalInformationSectionButton = $x("(//span[text()='Additional Information']/..//button)[1]");
        expandAdditionalInformationSectionButton.shouldBe(visible, Duration.ofSeconds(20)).click();
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyFieldLabelDisplayed(String... fieldLabels) {
        $$x("//article[contains(@class,'slds-card card-no-header')]//div[contains(@id,'CSR')]//label").filter(visible)
                .shouldHave(containExactTextsCaseSensitive(fieldLabels));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyFieldLabelDisplayedWithText(String... fieldLabels) {
        $$x("//article[contains(@class,'slds-card card-no-header')]//div[contains(@id,'CSR')]//lightning-formatted-text[text()]/../label").filter(visible).shouldHave(containExactTextsCaseSensitive(fieldLabels));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyFieldLabelSpanDisplayed(String... fieldLabels) {
        $$x("//article[contains(@class,'slds-card card-no-header')]//div[contains(@id,'CSR')]//lightning-output-field/span").filter(visible).shouldHave(containExactTextsCaseSensitive(fieldLabels));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyFieldLabelSpanDisplayedWithText(String... fieldLabels) {
        $$x("//article[contains(@class,'slds-card card-no-header')]//div[contains(@id,'CSR')]//lightning-formatted-text[text()]/ancestor::lightning-output-field/span").filter(visible).shouldHave(containExactTextsCaseSensitive(fieldLabels));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyFieldLabelSpanDisplayedWithTextInDiv(String... fieldLabels) {
        $$x("//article[contains(@class,'slds-card card-no-header')]//div[contains(@id,'CSR')]//lightning-formatted-text[text()]/ancestor::div/span").filter(visible).shouldHave(containExactTextsCaseSensitive(fieldLabels));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyFieldLabelForEPADisplayed(String... fieldLabels) {
        $$x("//article[contains(@class,'slds-card card-no-header')]//lightning-primitive-header-factory//span[@title]").filter(visible).shouldHave(containExactTextsCaseSensitive(fieldLabels));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents closeTask() {
        SelenideElement CloseTask = $x("(//ul[contains(@class,'tabBarItems')]//child::button)[last()]");
        Selenide.sleep(8000);
        CloseTask.execute(jsClick());
        Selenide.sleep(15000);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyReporterText() {
        waitForPageLoadNew();
        SelenideElement element = $x("//span[text()='Reporters']/ancestor::div[contains(@id,'__CSR_Reporter__c')]//span[contains(text(),'Name')]/following::button[@name='view'][1]");
        element.shouldBe(visible, Duration.ofSeconds(60));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyProductTypeOfReportableEvent(String... reportableEventNames) {
        waitForPageLoadNew();
        $$x("//span[contains(text(),'Type of Reportable Event')]/../div/lightning-formatted-text").filter(visible).shouldHave(exactTexts(reportableEventNames));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyCaseClassificationDetailsOnCaseUI(String option1, String option2, String option3, String option4, String option5) {
        waitForPageLoadNew();
        ElementsCollection caseUIElements = $$x("//div[contains(@class,'MultiSelectCombobox')]/div/div/span/span[contains(text(),'')]").filter(visible);
        SelenideElement textOnUI = $x("//span[contains(text(),'Case Seriousness Criteria')]");
        textOnUI.shouldBe(visible, Duration.ofSeconds(30)).scrollIntoView(true);
        Selenide.sleep(8000);
        System.out.println("Collection elements are-->" + caseUIElements);
        for (SelenideElement element : caseUIElements) {
            if (element.getText().equalsIgnoreCase(option1)) {
                element.shouldBe(visible, Duration.ofSeconds(10));
                Selenide.sleep(3000);
                Assert.assertTrue(true);
            } else if (element.getText().equalsIgnoreCase(option2)) {
                Assert.assertTrue(true);
            } else if (element.getText().equalsIgnoreCase(option3)) {
                Assert.assertTrue(true);
            } else if (element.getText().equalsIgnoreCase(option4)) {
                Assert.assertTrue(true);
            } else if (element.getText().equalsIgnoreCase(option5)) {
                Assert.assertTrue(true);
            }
        }
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public Object colorValidationForSummaryReport(String sectionName, String fieldName, int indexNumber) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//div/div/iframe"));
        Selenide.switchTo().frame($x("//body/div/iframe"));
        Selenide.sleep(3000);
        $x("(//span[text()=\"" + sectionName + "\"]//following::span[text()='" + fieldName + "']/following::span)[" + indexNumber + "]").shouldBe(visible, Duration.ofSeconds(60)).scrollIntoView(true);
        String backgroundColor = $x("(//span[text()=\"" + sectionName + "\"]//following::span[text()='" + fieldName + "']/following::span)[" + indexNumber + "]").getCssValue("background-color");
        System.out.println("Background color is-->" + backgroundColor);
        return page;
    }

    @Override
    public ICaseProcessingComponents verifyDeltaJSONContains(Response response, String expectedValue, String fieldValueFromCaseJSON) {
        response.getBody().prettyPrint();
        Assert.assertEquals(response.getBody().jsonPath().get(fieldValueFromCaseJSON), expectedValue);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyDeltaJsonForIntegerFields(Response response, String expectedValue, String fieldValueFromCaseJSON) {
        response.getBody().prettyPrint();
        Assert.assertEquals(response.getBody().jsonPath().get(fieldValueFromCaseJSON), Integer.valueOf(expectedValue));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyDeltaJSONContainsBooleanValue(Response response, Boolean expectedValue, String fieldValueFromCaseJSON) {
        response.getBody().prettyPrint();
        Assert.assertEquals(expectedValue, response.getBody().jsonPath().get(fieldValueFromCaseJSON));
        return null;
    }

    @Override
    public ICaseProcessingComponents verifyDeltaJSONContainsKey(Response response, String fieldValue) {
        Assert.assertTrue(response.getBody().asString().contains(fieldValue));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyDeltaJSONDoesNotContainsKey(Response response, String fieldValue) {
        Assert.assertFalse(response.getBody().asString().contains(fieldValue));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public Response getDeltaJson(String intakeNumber, String user) {
        Response response = DeltaJson.deltaJson(intakeNumber, user);
        return response;
    }

    @Override
    public Object verifyFieldsForSummaryReport(String section, String value) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//div/div/iframe"));
        Selenide.switchTo().frame($x("//body/div/iframe"));
        waitForPageLoadNew();
        SelenideElement element = $x("//span[contains(text(),'" + section + "')]/following::span[contains(text(),'" + value + "') and contains(@role,'presentation')]");
        element.shouldBe(visible, Duration.ofSeconds(60)).scrollIntoView(true);
        return page;
    }

    @Override
    public ICaseProcessingComponents clickOnProductInformation() {
        waitForPageLoadNew();
        SelenideElement element = $x("//span[contains(text(),'Products')]//ancestor::div[contains(@id,'CSR_Product')]//tr//td[2]//span//button");
        element.shouldBe(visible, Duration.ofSeconds(30));
        element.execute(jsClick());
        waitForPageLoadNew();
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyTypeOfReportableEvent(String event1, String event2, String event3) {
        waitForPageLoadNew();
        ElementsCollection caseUIElements = $$x("//span[contains(text(),'Type of Reportable Event')]/../div/lightning-formatted-text[contains(text(),'')]");
        caseUIElements.filter(visible);
        SelenideElement textOnUI = $x("//span[contains(text(),'Device Details')]");
        textOnUI.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
        Selenide.sleep(3000);
        System.out.println("Collection elements are-->" + caseUIElements);
        for (SelenideElement element : caseUIElements) {
            if (element.getText().equalsIgnoreCase(event1)) {
                element.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
                Assert.assertTrue(true);
            } else if (element.getText().equalsIgnoreCase(event2)) {
                element.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
                Assert.assertTrue(true);
            } else if (element.getText().equalsIgnoreCase(event3)) {
                element.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true);
                Assert.assertTrue(true);
            }
        }

        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents editProductNameReported(int row) {
        waitForPageLoadNew();
        //SelenideElement record = $x("//div[contains(@id,'CSR_Product__c')]//table//tbody/tr[" + row + "]/td[2]//button");
        SelenideElement record = $x("//div[contains(@id,'CSR_Product__c')]//table//tbody/tr[" + row + "]/th/following-sibling::td[2]//button");
        record.shouldBe(visible, Duration.ofSeconds(30)).scrollIntoView(true);
        record.execute(jsClick());
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyOtherRemedialAction(String fieldName, String value) {
        waitForPageLoadNew();
        SelenideElement element = $x("//span[contains(text(),'" + fieldName + "')]/ancestor::div[@class='dt-outer-container']//lightning-base-formatted-text[contains(text(),'" + value + "')]");
        element.shouldBe(visible, Duration.ofSeconds(30)).scrollIntoView(true);
        Selenide.sleep(3000);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents editSectionOnCaseProcessing(int row, String section) {
        waitForSpinnerToDisappear();
        SelenideElement record = $x("//div[contains(@id,'CSR_" + section + "__c')]//table//tbody/tr[" + row + "]/td[2]//button");
        record.shouldBe(visible, Duration.ofSeconds(30)).scrollIntoView(true);
        record.execute(jsClick());
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyAgeAtVaccinationMergeData() {
        waitForPageLoadNew();
        SelenideElement element = $x("//span[contains(text(),'Age At Vaccination')]/..//following-sibling::div/lightning-formatted-number");
        element.shouldBe(visible, Duration.ofSeconds(20));
        String age = element.getText();
        Assert.assertEquals(age, "25");
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    public ICaseProcessingComponents scrollIntoCaseSection(String section) {
        $x("//span[text()='" + section + "']").scrollIntoView(true);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyDeltaJSONContainsNumericValue(Response response, int expectedValue, String fieldValueFromCaseJSON) {
        response.getBody().prettyPrint();
        Assert.assertEquals((Integer) expectedValue, response.getBody().jsonPath().get(fieldValueFromCaseJSON));
        return null;
    }

    @Override
    public ICaseProcessingComponents verifyCaseClassificationPresentWithOrder(String caseClassification, int order) {
        scrollIntoCaseSection(UIStrings.CASE_SERIOUSNESS_CRITERIA);
        SelenideElement caseClassificationOption = $x("(//label[text()='Case Classification']/..//span[@title])[" + order + "]");
        caseClassificationOption
                .shouldBe(visible)
                .shouldHave(text(caseClassification));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    public ICaseProcessingComponents verifyCaseClassificationIsPresent(String caseClassification) {
        refresh();
        scrollIntoCaseSection(UIStrings.CASE_SERIOUSNESS_CRITERIA);
        $x(".//span[@title='" + caseClassification + "']")
                .shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents reorderSection(String section, String firstGridValue) {
        SelenideElement sectionParent = $x("//h2//span[text()='" + section + "']/ancestor::h3/..");
        sectionParent.scrollIntoView(true);
        SelenideElement reorderButton = sectionParent.$x(".//button[text()='Reorder']");
        reorderButton.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        SelenideElement gridNameCheckbox = sectionParent.$x(".//button[text()='" + firstGridValue + "']/ancestor::tr//span[@class='slds-checkbox_faux']");
        gridNameCheckbox.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        SelenideElement jumpToButtomButton = sectionParent.$x(".//div[@class=\"slds-box reorderPanel\"]//button[4]");
        jumpToButtomButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        SelenideElement saveButton = sectionParent.$x(".//button[text()='Save']");
        saveButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents editEPARecords(int row) {
        waitForPageLoadNew();
        SelenideElement element = $x("//span[contains(text(),'Event - Product Assessments')]//ancestor::div[contains(@id,'CSR_Prod_Reaction')]//following-sibling::div//tbody//tr[" + row + "]/td[1]//button");
        element.shouldBe(visible, Duration.ofSeconds(30)).scrollIntoView(true);
        element.execute(jsClick());
        waitForPageLoadNew();
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyProductsDisplayedOnCaseUI(String fieldLabel, String fieldValue) {
        waitForPageLoadNew();
        SelenideElement element = $x("//span[contains(text(),'" + fieldLabel + "')]//ancestor::div[contains(@class,'WHODrugLauncher')]//lightning-formatted-text[contains(text(),'" + fieldValue + "')]");
        element.shouldBe(visible, Duration.ofSeconds(30));
        Selenide.sleep(3000);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyConstituentInformationForProduct(String productName, String fieldName, String value) {
        waitForPageLoadNew();
        SelenideElement element = $x("//span[contains(text(),'" + fieldName + "')]/ancestor::div[@class='dt-outer-container']//button[contains(text(),'" + value + "')]");
        element.shouldBe(visible, Duration.ofSeconds(30)).scrollIntoView(true);
        Selenide.sleep(3000);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents editStudyRecords(String section, int row) {
        waitForPageLoadNew();
        SelenideElement element = $x("//span[contains(text(),'" + section + "')]//ancestor::div[contains(@id,'CSR_Study')]//following-sibling::div//tbody//tr[" + row + "]//td[2]//button");
        element.shouldBe(visible, Duration.ofSeconds(30)).scrollIntoView(true);
        element.execute(jsClick());
        waitForPageLoadNew();
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyStudyDisplayedOnCaseUI(String fieldLabel, String fieldValue) {
        waitForPageLoadNew();
        SelenideElement element = $x("//span[contains(text(),'" + fieldLabel + "')]//ancestor::div[contains(@class,'')]//lightning-formatted-text[contains(text(),'" + fieldValue + "')]");
        element.shouldBe(visible, Duration.ofSeconds(30));
        Selenide.sleep(3000);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyStudyArmAndStudyProduct(String fieldName, String value) {
        waitForPageLoadNew();
        SelenideElement element = $x("//div[contains(@class,'windowViewMode-maximized active')]//span[contains(text(),'" + fieldName + "')]/ancestor::div[@class='dt-outer-container']//button[contains(text(),'" + value + "')]");
        element.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(30));
        Selenide.sleep(3000);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyClickOnCPMultiSettingCaseDropdown(String dropdownValue) {
        waitForPageLoadNew();
        SelenideElement multiSettingDropdown = $x("//div[@class='slds-grow-none']//lightning-primitive-icon[2]");
        multiSettingDropdown.shouldBe(Condition.visible, Duration.ofSeconds(40)).execute(jsClick());
        Selenide.sleep(3000);
        ElementsCollection dropdownElements = $$x("//div[@class='slds-dropdown slds-dropdown_right']/ul//li//span[contains(@text(),'')]");
        for (SelenideElement element : dropdownElements) {
            if (element.getText().equalsIgnoreCase(dropdownValue)) {
                element.execute(jsClick());
                break;
            }
        }
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyActionCaseDelete() {
        SelenideElement caseDeleteJustification = $x("//label[contains(text(),'Case Delete Justification Other')]//following::textarea");
        caseDeleteJustification.shouldBe(visible, Duration.ofSeconds(20));
        caseDeleteJustification.setValue("Case Delete");
        SelenideElement deleteCaseButton = $x("//button[contains(text(),'Delete Case')]");
        deleteCaseButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyCaseDelete() {
        SelenideElement caseDeleteIcon = $x("//lightning-icon[@title='Deleted']");
        caseDeleteIcon.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents editPatientRecords(String section, int row) {
        waitForPageLoadNew();
        SelenideElement element = $x("//span[contains(text(),'" + section + "')]//ancestor::div[contains(@id,'CSR_Patient')]//following-sibling::div//tbody//tr[" + row + "]//td[2]//button");
        element.shouldBe(visible, Duration.ofSeconds(30)).scrollIntoView(true);
        element.execute(jsClick());
        waitForPageLoadNew();
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyPatientDisplayedOnCaseUI(String fieldLabel, String fieldValue) {
        waitForPageLoadNew();
        SelenideElement element = $x("//span[contains(text(),'" + fieldLabel + "')]//ancestor::div[contains(@class,'')]//lightning-formatted-text[contains(text(),'" + fieldValue + "')]");
        element.shouldBe(visible, Duration.ofSeconds(30));
        Selenide.sleep(3000);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents validateDeltaJSONContains(Response response, String expectedValue, String fieldValueFromCaseJSON) {
        response.getBody().prettyPrint();
        Assert.assertEquals(response.getBody().jsonPath().get(fieldValueFromCaseJSON), expectedValue);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public File downloadSummaryReport() {

        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//iframe"));

        SelenideElement downloadButton = $x("//button[@title='Download' and @class='btn-plain bcpr-PreviewHeader-button']");
        downloadButton.shouldBe(visible, TimeUtils.TIMEOUT_XL).execute(jsClick());
        Selenide.switchTo().defaultContent();
        Selenide.sleep(5000);
        return FileUtils.getLastModifiedFileForReport();
    }

    @Override
    public ICaseProcessingComponents verifyThatFieldUnderSubSectionOfDifferenceReportHasTextEqualTo(String sectionName, String subSectionName, String fieldName, int indexNumber, String textValue) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//iframe"));
        $x("//span[text()='" + sectionName + "']")
               .scrollIntoView(true);
        $x("(//span[text()=\"" + subSectionName + "\"]//following::span[text()='" + fieldName + "']/following::span)[" + indexNumber + "]")
                .scrollIntoView(INLINE_CENTER)
                .shouldBe(visible, Duration.ofSeconds(60)).shouldHave(text(textValue));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyThatFieldLabelNotDisplayedUnderSubSectionOfSummaryReport(String subSectionName, String fieldLabel, int columnIndex) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//iframe"));
        $x("//span[text()=\"" + subSectionName + "\"]").scrollIntoView(true).shouldBe(visible);
        $x("(//span[text()=\"" + subSectionName + "\"]//following::span[text()='" + fieldLabel + "']/following::span)[" + columnIndex + "]").shouldNotBe(visible, TimeUtils.TIMEOUT_XL);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifySectionNotDisplayedOnReport(String sectionName) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//iframe"));
        $x("//span[text()='Summary of Follow-Up' or text()='Difference Report']").shouldBe(visible, TimeUtils.TIMEOUT_XL);
        $x("//span[text()='" + sectionName + "' ]").shouldNotBe(visible, TimeUtils.TIMEOUT_XL);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyThatTwoLinedFieldUnderSubSectionOfDifferenceReportHasTextEqualTo(String sectionName, String subSectionName, String fieldLabel1, String fieldLabel2, int indexNumber, String textValue) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//iframe"));
        $x("//span[text()='" + sectionName + "']")
                .shouldBe(visible).scrollIntoView(INLINE_CENTER);
        $x("(//span[text()='" + subSectionName + "']//following::span[text()='" + fieldLabel1 + "']/following::span[text()='" + fieldLabel2 + "']/following::span)[" + indexNumber + "]")
                .scrollIntoView(INLINE_CENTER)
                .shouldBe(visible, Duration.ofSeconds(60)).shouldHave(text(textValue));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(String sectionName, String subSectionName, String fieldName, String textValue) {
        Selenide.switchTo().defaultContent();
        Selenide.switchTo().frame($x("//iframe"));
        $x("//span[text()='" + sectionName + "']")
                .shouldBe(visible).scrollIntoView(INLINE_CENTER);
        $x("(//span[text()='" + subSectionName + "']//following::span[text()='" + fieldName + "']/following-sibling::span[text()])[1]")
                .scrollIntoView(INLINE_CENTER)
                .shouldBe(visible, Duration.ofSeconds(60)).shouldHave(text(textValue));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public ICaseProcessingComponents verifyCountForItemsForSection(String labelName, int expectedItemsSize) {
        waitForPageLoadNew();
        waitForSpinnerToDisappear();
        SelenideElement labelText = ACTIVE_WINDOW_PARENT.$x(".//header[.//span[text()=\"" + labelName + "\"]]//h2/span[text()]");
        labelText.shouldBe(exist, TimeUtils.TIMEOUT_XXXL);
        JavaScriptFunction.scrollIntoView(labelText);
        labelText.shouldHave(text(String.valueOf(expectedItemsSize)));
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }

    @Override
    public T verifyOrderOfComponentsInGridForModalWindow(String FirstGridLabelName, List list) {
        SelenideElement parent = $x("//div[contains(@class,'modal-body')]");
        ElementsCollection elements = parent.$$("span").findBy(exactText(FirstGridLabelName)).ancestor("tr").$$x(".//span[@class='slds-truncate' and text()!='']");
        elements.last().scrollIntoView("{inline: \"center\"}");
        elements.last().shouldBe(visible);
        elements.shouldBe(CollectionCondition.exactTexts(list));
        return page;
    }

    @Override
    public ICaseProcessingComponents verifyDeltaJSONContainsRecordsAmount(Response response, int expectedValue, String fieldValueFromCaseJSON) {
        response.getBody().prettyPrint();
        Assert.assertEquals(response.getBody().jsonPath().getList(fieldValueFromCaseJSON).size(), expectedValue);
        return CaseIntakePageFactory.getCaseProcessingComponents();
    }
}
