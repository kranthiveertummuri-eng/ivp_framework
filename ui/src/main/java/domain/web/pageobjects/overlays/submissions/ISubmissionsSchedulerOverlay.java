package domain.web.pageobjects.overlays.submissions;

import data.dto.SubmissionsReportFormDto;
import domain.web.pageobjects.pages.submissions.ISubmissionsPage;

public interface ISubmissionsSchedulerOverlay {
    ISubmissionsSchedulerOverlay fillAllFields(SubmissionsReportFormDto submissionsReportFormDto);

    ISubmissionsPage clickSave();
}
