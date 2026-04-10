package domain.web.page_objects_unified.overlays;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.page_objects_unified.pages.IEventProductAssessmentFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import reporting.ExtentReports.ExtentTestManager;
import utils.JavaScriptFunction;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.INLINE_CENTER;

public class EPALicensesOverlay implements IEPALicensesOverlay {

    SelenideElement parent = $x("//*[contains(@class,'modal-body')]");
    SelenideElement heading = $x("//*[contains(@class,'modal')] //h2[contains(text(),'Licenses')]");


    @Override
    public IEPALicensesOverlay verifySaveAndCancelButtonsAndClick(String button) {

        parent.$x(".//*[text()='Save']").shouldBe(Condition.visible, Duration.ofSeconds(20));
        parent.$x(".//*[text()='Cancel']").shouldBe(Condition.visible, Duration.ofSeconds(20));


        parent.$x(".//*[text()='" + button + "']").shouldBe(Condition.visible, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getEPALicensesOverlay();
    }


    @Override
    public IEPALicensesOverlay verifyAllListednessPicklistValue(String value) {
        List<String> countries = parent.
                $$x(".//table//tbody//tr //td[contains(@data-label,'Country')] //lightning-base-formatted-text")
                .stream().map(e -> e.getText()).collect(Collectors.toList());

        countries.forEach(country -> verifyListednessPicklistValue(country, value));

        return UnifiedPageFactory.getEPALicensesOverlay();
    }

    @Override
    public IEPALicensesOverlay verifyAllJustificationPicklistValue(String value) {
        List<String> countries = parent.
                $$x(".//table//tbody//tr //td[contains(@data-label,'Country')] //lightning-base-formatted-text")
                .stream().map(e -> e.getText()).collect(Collectors.toList());

        countries.forEach(country -> verifyJustificationPicklistValue(country, value));

        return UnifiedPageFactory.getEPALicensesOverlay();
    }

    @Override
    public IEPALicensesOverlay verifyAllJustificationTextValue(String value) {
        List<String> countries = parent.
                $$x(".//table//tbody//tr //td[contains(@data-label,'Country')] //lightning-base-formatted-text")
                .stream().map(e -> e.getText()).collect(Collectors.toList());

        countries.forEach(country -> verifyJustificationTextValue(country, value));

        return UnifiedPageFactory.getEPALicensesOverlay();
    }


    @Override
    public IEPALicensesOverlay verifyParentDataSheetValuesInLicenseModelTable(List<String> values) {
        List<String> countries = parent.
                $$x(".//table//tbody//tr //td[contains(@data-label,'Country')] //lightning-base-formatted-text")
                .stream().map(e -> e.getText()).collect(Collectors.toList());

        Map<String,List<String>> map = new HashMap<>();
        countries.forEach(country->map.put(country,values));
ExtentTest manager = ExtentTestManager.getTest().createNode("Verifying Parent Data sheet values");

        map.forEach((k,v)->{
            System.out.println("Verifying country --> "+k);
        manager.log(Status.INFO,"Verifying country --> "+k);
            verifyListednessPicklistValue(k,v.get(0));
            verifyJustificationPicklistValue(k,v.get(1));
            verifyJustificationTextValue(k,v.get(2));
        });
        return UnifiedPageFactory.getEPALicensesOverlay();
    }

 @Override
    public IEPALicensesOverlay verifyParentDataSheetValuesInLicenseModelTable(List<String> values, List<String> countryToRemove) {
        List<String> countries = parent.
                $$x(".//table//tbody//tr //td[contains(@data-label,'Country')] //lightning-base-formatted-text")
                .stream().map(e -> e.getText()).collect(Collectors.toList());

        countries.removeAll(countryToRemove);
     System.out.println(countries);
        Map<String,List<String>> map = new HashMap<>();
        countries.forEach(country->map.put(country,values));


        map.forEach((k,v)->{
            verifyListednessPicklistValue(k,v.get(0));
            verifyJustificationPicklistValue(k,v.get(1));
            verifyJustificationTextValue(k,v.get(2));
        });
        return UnifiedPageFactory.getEPALicensesOverlay();
    }



    @Override
    public IEPALicensesOverlay verifyAllParentDataSheetValuesAreEditable() {
        List<String> countries = parent.
                $$x(".//table//tbody//tr //td[contains(@data-label,'Country')] //lightning-base-formatted-text")
                .stream().map(e -> e.getText()).collect(Collectors.toList());


        countries.forEach((k)->{
            verify_Listedness_Justification_JustificationText_Are_Editable(k);
        });

        return UnifiedPageFactory.getEPALicensesOverlay();
    }


    @Override
    public IEPALicensesOverlay verifyListednessPicklistValue(String country, String value) {

        SelenideElement listednessField = parent.
                $x(".//*[text()='" + country + "']/ancestor::td/following-sibling::td[contains(@data-label,'Listedness')] //span[@title]")
                .shouldBe(visible, Duration.ofSeconds(30));

        Assert.assertEquals(listednessField.getText(), value);

        return UnifiedPageFactory.getEPALicensesOverlay();

    }


    @Override
    public IEPALicensesOverlay verifyJustificationPicklistValue(String country, String value) {

        SelenideElement listednessField = parent.
                $x(".//*[text()='" + country + "']/ancestor::td/following-sibling::td[contains(@data-label,'Justification')] //span[@title]")
                .shouldBe(visible, Duration.ofSeconds(30));
        Assert.assertEquals(listednessField.getText(), value);

        return UnifiedPageFactory.getEPALicensesOverlay();

    }

    @Override
    public IEPALicensesOverlay verifyJustificationTextValue(String country, String value) {

        SelenideElement listednessField = parent.
                $x(".//*[text()='" + country + "']/ancestor::td/following-sibling::td[@data-label='Justification Text'] //lightning-base-formatted-text")
                .shouldBe(visible, Duration.ofSeconds(30))
                .scrollIntoView(INLINE_CENTER);
        Assert.assertEquals(listednessField.getText(), value);

        return UnifiedPageFactory.getEPALicensesOverlay();

    }
    @Override
    public IEPALicensesOverlay verify_Listedness_Justification_JustificationText_Are_Editable(String country)
    {
        SelenideElement listednessField = parent.
                $x(".//*[text()='" + country + "']/ancestor::td/following-sibling::td[contains(@data-label,'Listedness')]");

        Selenide.executeJavaScript("arguments[0].click();", listednessField);
        Selenide.executeJavaScript("arguments[0].focus();", listednessField);
        Selenide.executeJavaScript("arguments[0].click();", listednessField);

        listednessField.$x(".//button").shouldBe(Condition.enabled, Duration.ofSeconds(20));

        SelenideElement justificationTextField = parent.
                $x(".//*[text()='" + country + "']/ancestor::td/following-sibling::td[@data-label='Justification Text']");

        Selenide.executeJavaScript("arguments[0].click();", justificationTextField);
        Selenide.executeJavaScript("arguments[0].focus();", justificationTextField);
        Selenide.executeJavaScript("arguments[0].click();", justificationTextField);

        justificationTextField.$x(".//button").shouldBe(Condition.enabled, Duration.ofSeconds(20));

        SelenideElement justificationField = parent.
                $x(".//*[text()='" + country + "']/ancestor::td/following-sibling::td[@data-label='Justification']");

        Selenide.executeJavaScript("arguments[0].click();", justificationField);
        Selenide.executeJavaScript("arguments[0].focus();", justificationField);

        justificationField.$x(".//button").shouldBe(Condition.enabled, Duration.ofSeconds(20));

        return UnifiedPageFactory.getEPALicensesOverlay();

    }


    public IEPALicensesOverlay enterListednessPicklistValue(String country, String value) {

        SelenideElement listednessField = parent.
                $x(".//*[text()='" + country + "']/ancestor::td/following-sibling::td[contains(@data-label,'Listedness')]");

        Selenide.executeJavaScript("arguments[0].click();", listednessField);
        Selenide.executeJavaScript("arguments[0].focus();", listednessField);

        listednessField.$x(".//button").shouldBe(Condition.enabled, Duration.ofSeconds(20)).execute(jsClick());

        parent.$x(".//button[@role='combobox']").shouldBe(Condition.enabled, Duration.ofSeconds(20)).execute(jsClick());
        parent.$x(".//div[@role='listbox'] //span[text()='" + value + "']")
                .shouldBe(Condition.visible, Duration.ofSeconds(20)).execute(jsClick());

        actions().sendKeys(Keys.TAB).perform();

        return UnifiedPageFactory.getEPALicensesOverlay();

    }


    /**
     * This method is used to verify  labels are not editable
     * first value should be country and next values should be labels
     *
     * @param labels : eg. Unites States, License Name, etc..,
     */
    @Override
    public IEPALicensesOverlay verifyNonEditableFields(String... labels) {

        for (int i = 1; i < labels.length; i++) {
            System.out.println("verifying " + labels[i] + " is not editable");
            parent.$x(".//*[text()='" + labels[0] + "']/ancestor::tr //*[contains(@data-label,'" + labels[i] + "')] //button")
                    .shouldNotBe(exist, Duration.ofSeconds(30));
        }

        //xpath for future reference for edit button
        //*[text()='United States']/ancestor::tr //*[contains(@data-label,'')] //button


        return UnifiedPageFactory.getEPALicensesOverlay();

    }


    @Override
    public IEPALicensesOverlay enterJustificationTextValue(String country, String value) {

       Selenide.sleep(5000);

        SelenideElement justificationTextField = parent.
                $x(".//*[text()='" + country + "']/ancestor::td/following-sibling::td[@data-label='Justification Text']");

        Selenide.executeJavaScript("arguments[0].focus();", justificationTextField);
        Selenide.executeJavaScript("arguments[0].click();", justificationTextField);

        Selenide.executeJavaScript("arguments[0].click();",
        justificationTextField.$x(".//button").shouldBe(Condition.enabled, Duration.ofSeconds(20)));


        parent.$x(".//label[text()='Justification Text']/parent::*//input")
                .shouldBe(exist, Duration.ofSeconds(20)).setValue(value);

        actions().sendKeys(Keys.TAB).perform();

        return UnifiedPageFactory.getEPALicensesOverlay();

    }


    @Override
    public IEPALicensesOverlay enterJustificationPicklistValue(String country, String value) {

        SelenideElement justificationField = parent.
                $x(".//*[text()='" + country + "']/ancestor::td/following-sibling::td[@data-label='Justification']");

        Selenide.executeJavaScript("arguments[0].click();", justificationField);
        Selenide.executeJavaScript("arguments[0].focus();", justificationField);

        justificationField.$x(".//button").shouldBe(Condition.enabled, Duration.ofSeconds(20)).execute(jsClick());

        parent.$x(".//button[@role='combobox']").shouldBe(Condition.enabled, Duration.ofSeconds(20)).execute(jsClick());
        parent.$x(".//div[@role='listbox'] //span[text()='" + value + "']")
                .shouldBe(Condition.visible, Duration.ofSeconds(20)).execute(jsClick());

        actions().sendKeys(Keys.TAB).perform();

        return UnifiedPageFactory.getEPALicensesOverlay();

    }

    @Override
    public IEventProductAssessmentFullView closeLicenseModelWindow() {
        $x("//div[contains(@class, 'modal-body')]/parent::*//button[contains(@title,'Close')]").
                shouldBe(visible, Duration.ofSeconds(25)).execute(jsClick());
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEPALicensesOverlay verifyLicenseModelHeaders(List<String> expectedHeaders) {
        List<String> actualHeader = $$x("//div[contains(@class, 'modal-body')] //lightning-primitive-header-factory //span[@title!='Row Number']")
                .stream().map(e -> e.getText()).collect(Collectors.toList());
        System.out.println(actualHeader);
        Assert.assertTrue(actualHeader.equals(expectedHeaders));
        return UnifiedPageFactory.getEPALicensesOverlay();
    }


    @Override
    public IEPALicensesOverlay verifyJustificationTextErrorMessage(boolean status) {
        if (status)
            $x("//*[contains(@class,'modal-body')] //*[text()='Justification text can be added only when Justification is selected as \"Other\".']")
                    .shouldBe(visible, Duration.ofSeconds(25));
        else
            $x("//*[contains(@class,'modal-body')] //*[text()='Justification text can be added only when Justification is selected as \"Other\".']")
                    .shouldNotBe(visible, Duration.ofSeconds(25));
        return UnifiedPageFactory.getEPALicensesOverlay();
    }


}
