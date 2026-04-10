package utils.wsc;

import data.enums.AppUser;
import domain.web.pageobjects.pages.APIPageFactory;
import org.testng.Assert;
import utils.TimeUtils;
import utils.wsc.api_query.RefProductIngredientQuery;

public class APIVerify implements IAPIVerify {


    @Override
    public IAPIVerify verifyIntakeMrdJustificationOther(String intakeName, AppUser appUser, String expectedMrdJustificationOther) {
        TimeUtils.tryWaitUntil(() -> !APIPageFactory.getCaseQuery().getMrdJustificationOtherByIntakeName(intakeName, appUser).isEmpty());
        Assert.assertEquals(APIPageFactory.getCaseQuery().getMrdJustificationOtherByIntakeName(intakeName, appUser), expectedMrdJustificationOther, "Mrd Justification Other does not match");
        return APIPageFactory.getAPIVerify();
    }
    @Override
    public IAPIVerify verifyCompanyProductFlagByIntakeIdAndProductNameAsReported(String intakeId, String productNameAsReported, String expectedCompanyProductFlag) {
        TimeUtils.tryWaitUntil(() -> APIPageFactory.getProductQuery().getCompanyProductFlagByIntakeIdAndProductNameAsReported(intakeId, productNameAsReported).equals(expectedCompanyProductFlag));
        Assert.assertEquals(APIPageFactory.getProductQuery().getCompanyProductFlagByIntakeIdAndProductNameAsReported(intakeId, productNameAsReported), expectedCompanyProductFlag, "Company Product Flag does not match");
        return APIPageFactory.getAPIVerify();
    }
    @Override
    public IAPIVerify verifyCompanyProductFlagByCaseIdAndProductNameAsReported(String caseId, String productNameAsReported, String expectedCompanyProductFlag) {
        TimeUtils.tryWaitUntil(() -> APIPageFactory.getProductQuery().getCompanyProductFlagByCaseIdAndProductNameAsReported(caseId, productNameAsReported).equals(expectedCompanyProductFlag));
        Assert.assertEquals(APIPageFactory.getProductQuery().getCompanyProductFlagByCaseIdAndProductNameAsReported(caseId, productNameAsReported), expectedCompanyProductFlag, "Company Product Flag does not match");
        return APIPageFactory.getAPIVerify();
    }
    @Override
    public IAPIVerify verifyProductIngredientValueOfDisplayFieldFeature(String productName, String ingredientName, boolean display) {
        TimeUtils.tryWaitUntil(() -> RefProductIngredientQuery.getDisplayByProductNameAndIngredientNameS(productName, ingredientName) == display, TimeUtils.TIMEOUT_L);
        Assert.assertEquals(APIPageFactory.geRefProductIngredientQuery().getDisplayByProductNameAndIngredientName(productName, ingredientName), display, "Display value does not match");
        return APIPageFactory.getAPIVerify();
    }
    @Override
    public IAPIVerify verifyProductValueOfCompanyDrugCodeFieldFeature(String caseNumber, String productNameAsReported, String expectedCompanyDrugCode) {
        TimeUtils.tryWaitUntil(() -> APIPageFactory.getProductQuery().getCompanyDrugCodeByCaseNumberAndProductNameAsReported(caseNumber, productNameAsReported).equals(expectedCompanyDrugCode));
        Assert.assertEquals(APIPageFactory.getProductQuery().getCompanyDrugCodeByCaseNumberAndProductNameAsReported(caseNumber, productNameAsReported), expectedCompanyDrugCode, "ExpectedCompanyDrugCode value does not match");
        return APIPageFactory.getAPIVerify();
    }

}
