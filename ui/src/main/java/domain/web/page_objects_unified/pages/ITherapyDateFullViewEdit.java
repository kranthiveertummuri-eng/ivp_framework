package domain.web.page_objects_unified.pages;


public interface ITherapyDateFullViewEdit {

    ITherapyDateFullViewEdit clickOnNewButton();

    ITherapyDateFullViewEdit setTherapyStartDate(String startDate);

    ITherapyDateFullViewEdit verifyDATEErrorMessage(String dvcMessage);

    ICaseDetails clickSave();

    ITherapyDateFullViewEdit setTherapyEndDate(String endDate);

    ITherapyDateFullViewEdit setDeviceTherapyDuration(String duration, String durationUnit);


}
