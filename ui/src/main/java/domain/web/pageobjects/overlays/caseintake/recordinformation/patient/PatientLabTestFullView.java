package domain.web.pageobjects.overlays.caseintake.recordinformation.patient;

import com.codeborne.selenide.Selenide;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.apache.commons.lang3.StringUtils;
import org.testng.Assert;

public class PatientLabTestFullView implements IPatientLabTestFullView{
    private final FullViewComponent fullViewComponent = new FullViewComponent("CSR_Patient_Lab_Test__c");

    @Override
    public IPatientLabTestFullView verifyLabTestDate(String value) {
        Assert.assertEquals(Selenide.$x(".//div//*[contains(text(),'Lab Test Date')]/..//lightning-formatted-text").getText(), value.toUpperCase());
        return CaseIntakePageFactory.getPatientLabTestFullView();
    }

    @Override
    public IPatientLabTestFullView verifyLabTestReported(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText("Lab Test Reported"), value);
        return CaseIntakePageFactory.getPatientLabTestFullView();
    }

    @Override
    public IPatientLabTestFullView verifyNormalRangeLow(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText("Normal Range (Low)"), value);
        return CaseIntakePageFactory.getPatientLabTestFullView();
    }

    @Override
    public IPatientLabTestFullView verifyNormalRangeHigh(String  value) {
        Assert.assertEquals(fullViewComponent.getFieldText("Normal Range (High)"), value);
        return CaseIntakePageFactory.getPatientLabTestFullView();
    }

    @Override
    public IPatientLabTestFullView verifyResult(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText("Result"), value);
        return CaseIntakePageFactory.getPatientLabTestFullView();
    }

    @Override
    public IPatientLabTestFullView verifyLabTestUnit(String value) {
        Assert.assertEquals(Selenide.$x(".//div//*[text()='Lab Test Unit']/..//lightning-formatted-text").getText(), value.replaceAll("[\\[\\]]", StringUtils.EMPTY));
        return CaseIntakePageFactory.getPatientLabTestFullView();
    }
}
