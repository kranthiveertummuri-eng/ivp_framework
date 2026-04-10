package domain.web.page_objects_unified.pages;

public interface ITherapyDateFullView {

    ITherapyDateFullView verifyStartDate(String startDate);

    ITherapyDateFullView verifyEndDate(String endDate);

    ITherapyDateFullView verifyTherapyDuration(String duration, String durationUnit);


}
