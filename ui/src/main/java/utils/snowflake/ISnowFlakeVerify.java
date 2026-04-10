package utils.snowflake;

import db.models.RefProductHierarchyModel;

public interface ISnowFlakeVerify {
    ISnowFlakeVerify verifyNonCompanyProductFlag(RefProductHierarchyModel productHierarchyModel, boolean expectedNonCompanyProductFlag);
}
