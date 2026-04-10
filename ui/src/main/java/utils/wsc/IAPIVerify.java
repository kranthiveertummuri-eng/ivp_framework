package utils.wsc;

import data.enums.AppUser;

public interface IAPIVerify {
    IAPIVerify verifyIntakeMrdJustificationOther(String intakeName, AppUser appUser, String expectedMrdJustificationOther);

    IAPIVerify verifyCompanyProductFlagByIntakeIdAndProductNameAsReported(String intakeId, String productNameAsReported, String expectedCompanyProductFlag);

    IAPIVerify verifyCompanyProductFlagByCaseIdAndProductNameAsReported(String caseId, String productNameAsReported, String expectedCompanyProductFlag);

    IAPIVerify verifyProductIngredientValueOfDisplayFieldFeature(String productName, String ingredientName, boolean display);

    IAPIVerify verifyProductValueOfCompanyDrugCodeFieldFeature(String caseNumber, String productNameAsReported, String expectedCompanyDrugCode);
}
