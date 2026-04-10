package utils.snowflake;

import db.models.RefProductHierarchyModel;
import domain.web.pageobjects.pages.SnowFlakePageFactory;
import org.testng.Assert;
import utils.TimeUtils;

public class SnowFlakeVerify implements ISnowFlakeVerify {


    @Override
    public ISnowFlakeVerify verifyNonCompanyProductFlag(RefProductHierarchyModel productHierarchyModel, boolean expectedNonCompanyProductFlag) {
        TimeUtils.tryWaitUntil(() -> productHierarchyModel.isNonCompanyProductFlag() == expectedNonCompanyProductFlag);
        Assert.assertEquals(productHierarchyModel.isNonCompanyProductFlag(), expectedNonCompanyProductFlag, "Non Company Product Flag does not match");
        return SnowFlakePageFactory.getSnowFlakeVerify();
    }

}
