package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.components.RelatedList;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;
import data.constans.UIStrings;

import static com.codeborne.selenide.Selenide.$x;

public class CompanyDiagnosisFullViewEdit implements ICompanyDiagnosisFullViewEdit {
    private SelenideElement parent = $x("(//div[contains(@class, 'windowViewMode-maximized active') or contains(@class, 'slds-modal__container')])[last()]");
    private final FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parent);


    @Override
    public ICompanyDiagnosisFullViewEdit setCompanyDiagnosisAndPressEnter(String companyDiagnosis) {
        fullViewEditComponent.setValueToInputFieldAndPressEnter(LocalizationUtils.translate(RelatedList.COMPANY_DIAGNOSIS.getText()), companyDiagnosis);
        return UnifiedPageFactory.getCompanyDiagnosisFullViewEdit();
    }

    @Override
    public ICompanyDiagnosisFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose() {
        Assert.assertTrue(fullViewEditComponent.checkIfEncodedSuccessfullyMessageExist());
        fullViewEditComponent.clickButton(UIStrings.CLOSE);
        return UnifiedPageFactory.getCompanyDiagnosisFullViewEdit();
    }

    @Override
    public ICompanyDiagnosisFullViewEdit verifyCompanyDiagnosis(String companyDiagnosis) {
        TimeUtils.tryWaitUntil(() -> companyDiagnosis.equals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(RelatedList.COMPANY_DIAGNOSIS.getText()))));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(RelatedList.COMPANY_DIAGNOSIS.getText())), companyDiagnosis);
        return UnifiedPageFactory.getCompanyDiagnosisFullViewEdit();
    }

    @Override
    public ICompanyDiagnosisFullViewEdit verifyCompanyDiagnosisMedDraLLT(String companyDiagnosisMedDraLLT) {
        TimeUtils.tryWaitUntil(() -> companyDiagnosisMedDraLLT.equals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.COMPANY_DIAGNOSIS_MED_DRA_LLT))));
        Assert.assertEquals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.COMPANY_DIAGNOSIS_MED_DRA_LLT)), companyDiagnosisMedDraLLT);
        return UnifiedPageFactory.getCompanyDiagnosisFullViewEdit();
    }

    @Override
    public ICompanyDiagnosisFullViewEdit verifyCompanyDiagnosisMedDraPT(String companyDiagnosisMedDraPT) {
        TimeUtils.tryWaitUntil(() -> companyDiagnosisMedDraPT.equals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.COMPANY_DIAGNOSIS_MED_DRA_PT))));
        Assert.assertEquals(fullViewEditComponent.getFieldMedDraText(LocalizationUtils.translate(UIStrings.COMPANY_DIAGNOSIS_MED_DRA_PT)), companyDiagnosisMedDraPT);
        return UnifiedPageFactory.getCompanyDiagnosisFullViewEdit();
    }

}
