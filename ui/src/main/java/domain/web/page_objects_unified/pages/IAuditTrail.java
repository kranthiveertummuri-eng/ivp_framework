package domain.web.page_objects_unified.pages;

public interface IAuditTrail {
    IAuditTrail switchToFrame();
    IAuditTrail clickOnObjectTypeLabel();
    IAuditTrail selectingObjectTypeCheckBox(String ObjectType);

    IAuditTrail selectingActionPerformedCheckBox(String checkBoxName);

    IAuditTrail clickOnObjectIdLabel();
    IAuditTrail selectingAndInsertingObjectIDName(String option, String value);
    IAuditTrail verifyDataLoadingForAuditTrail(String ItemNumber);

    IAuditTrail verifyChangeValueColumnText(String columnValue);

    IAuditTrail verifyOriginalValueColumnText(String columnValue);

    IAuditTrail openInExpandedView();

    IAuditTrail verifyOriginalValueColumnTextWithAttributeName(String originalValue, String attributeValue);

    IAuditTrail downloadInCSVFormat();

    IAuditTrail verifyChangedValueColumnTextWithAttributeName(String changedValue, String attributeValue);

    IAuditTrail clickOnResetFilters();

    IAuditTrail clickOnRefreshIcon();

    IAuditTrail clickOnActionTakenByLabel();

    IAuditTrail clickOnActionPerformedLabel();

    IAuditTrail selectingActionTakenBy(String Value);
}
