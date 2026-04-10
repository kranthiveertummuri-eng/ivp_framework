package utils.wsc.api_query;

import data.enums.AppUser;
import data.sobjectfields.RefProductIngredientFields;
import utils.wsc.WSC;


public class RefProductIngredientQuery implements IRefProductIngredientQuery {

    @Override
    public boolean getDisplayByProductNameAndIngredientName(String productName, String ingredientNameFormula) {
        String query = "SELECT " + RefProductIngredientFields.DISPLAY.getName() + " FROM " + RefProductIngredientFields.REF_PRODUCT_INGREDIENT_SOBJECT_NAME
                + " WHERE " + RefProductIngredientFields.PRODUCT_NAME.getName() + " ='" + productName + "'"
                + " AND " + RefProductIngredientFields.INGREDIENT_NAME_FORMULA.getName() + " ='" + ingredientNameFormula + "'";
        try {
            return Boolean.parseBoolean(WSC.queryAsUser(query, AppUser.SYSTEM_ADMIN_USER)[0].getSObjectField(RefProductIngredientFields.DISPLAY.getName()).toString());

        } catch (ArrayIndexOutOfBoundsException e) {
            throw new IllegalArgumentException("No record found for product name: " + productName + " and ingredient name: " + ingredientNameFormula);
        }
    }
    public static boolean getDisplayByProductNameAndIngredientNameS(String productName, String ingredientNameFormula) {
        return new RefProductIngredientQuery().getDisplayByProductNameAndIngredientName(productName, ingredientNameFormula);
    }

}
