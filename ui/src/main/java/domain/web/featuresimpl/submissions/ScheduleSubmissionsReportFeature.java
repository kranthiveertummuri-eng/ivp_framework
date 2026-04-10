package domain.web.featuresimpl.submissions;

import com.aventstack.extentreports.model.Report;
import data.dto.SubmissionsReportFormDto;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.ReportModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.NavigationMenu;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.SubmissionsBaseFeature;
import lombok.extern.java.Log;

import static utils.JavaScriptFunction.waitForHTML;

@Log
public class ScheduleSubmissionsReportFeature extends SubmissionsBaseFeature implements Feature {

    private final SubmissionsSearchParametersDto submissionsSearchParametersDto;
    private SubmissionsReportFormDto submissionsReportFormDto;
    private ReportModel reportModel;


    public ScheduleSubmissionsReportFeature(SubmissionsSearchParametersDto submissionsSearchParametersDto, SubmissionsReportFormDto submissionsReportFormDto) {
        this.submissionsSearchParametersDto = submissionsSearchParametersDto;
        this.submissionsReportFormDto = submissionsReportFormDto;
    }

    public ScheduleSubmissionsReportFeature(SubmissionsSearchParametersDto submissionsSearchParametersDto) {
        this.submissionsSearchParametersDto = submissionsSearchParametersDto;
    }

    public ScheduleSubmissionsReportFeature(SubmissionsSearchParametersDto submissionsSearchParametersDto, ReportModel reportModel) {
        this.submissionsSearchParametersDto = submissionsSearchParametersDto;
        this.reportModel = reportModel;
    }

    @Override
    public void init() {
        IGlobalHeader globalHeader = new GlobalHeader();
        if(!globalHeader.isCSOpen()){
            waitForHTML();
            globalHeader
                    .openAppLauncher()
                    .openApplication(SfAppName.SUBMISSIONS.getValue());
        }
        globalHeader.verifyAppName(SfAppName.SUBMISSIONS.getValue());
        openReportSchedulerPage();
    }

    @Override
    public void execute() {
        if(submissionsReportFormDto!=null) {
            UnifiedPageFactory.getNavigationMenu()
                    .openSubmissionsItem();
            SubmissionsPageFactory.getSubmissionsPage()
                    .expandSearchParameters()
                    .fillSearchFields(submissionsSearchParametersDto)
                    .clickSearchButton()
                    .clickNewButton(submissionsSearchParametersDto.getCaseNumber())
                    .fillAllFields(submissionsReportFormDto)
                    .clickSave()
                    .verifyReportWasSuccessfullyCreatedMessage();
        }if(reportModel!=null){
            UnifiedPageFactory.getNavigationMenu()
                    .openSubmissionsItem();
            SubmissionsPageFactory.getSubmissionsPage()
                    .expandSearchParameters()
                    .fillSearchFields(submissionsSearchParametersDto)
                    .clickSearchButton()
                    .addNewReport(submissionsSearchParametersDto.getCaseNumber())
                    .fillReportDetails(reportModel)
                    .save();
        }else {
            UnifiedPageFactory.getNavigationMenu()
                    .openSubmissionsItem();
            SubmissionsPageFactory.getSubmissionsPage()
                    .expandSearchParameters()
                    .fillSearchFields(submissionsSearchParametersDto)
                    .clickSearchButton();
        }
    }

}