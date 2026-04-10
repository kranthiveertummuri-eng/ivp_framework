package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import org.testng.Assert;

import static com.codeborne.selenide.Selenide.$x;

public class PatientLabTestFullView implements IPatientLabTestFullView {
    //private final SelenideElement parent=$x("//section[@class='tabContent active']");
    private final SelenideElement labTestMedDRALLT = $x("//label[text()='Lab Test - MedDRA LLT']/parent::*//lightning-formatted-text");
    private final SelenideElement labTestMedDRAPT = $x("//label[text()='Lab Test - MedDRA PT']/parent::*//lightning-formatted-text");
    private final SelenideElement labTestDate = $x("//span[text()=' Lab Test Date ']/parent::*//lightning-formatted-text");

    @Override
    public IPatientLabTestFullView verifyLabTestMedDRALLT(String LTMedDRALLT) {
        Assert.assertEquals(labTestMedDRALLT.getText(), LTMedDRALLT);
        //getCaseProcessingComponents(parent,this).verifyTextInFullView(parent,"Lab Test - MedDRA LLT",LTMedDRALLT);
        return UnifiedPageFactory.getPatientLabTestFullView();
    }

    @Override
    public IPatientLabTestFullView verifyLabTestMedDRAPT(String LTMedDRAPT) {
        Assert.assertEquals(labTestMedDRAPT.getText(), LTMedDRAPT);
        //getCaseProcessingComponents(parent,this).verifyTextInFullView(parent,"Lab Test - MedDRA PT",LTMedDRAPT);
        return UnifiedPageFactory.getPatientLabTestFullView();
    }

    @Override
    public IPatientLabTestFullView verifyLabTestDate(String string) {
        Assert.assertEquals(labTestDate.getText(), string);
        //getCaseProcessingComponents(parent,this).verifyTextInFullView(parent,"Lab Test - MedDRA PT",LTMedDRAPT);
        return UnifiedPageFactory.getPatientLabTestFullView();
    }
}
