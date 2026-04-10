package domain.web.featuresimpl.submissions.reportSubmission;

import data.enums.casesubmission.AttachmentType;
import data.models.caseSubmission.CaseModel;
import data.models.caseSubmission.ReportModel;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.submissions.reportsubmission.IManualSubmissionOverlay;
import domain.web.pageobjects.pages.submissions.SubmissionsBaseFeature;
import domain.web.pageobjects.pages.submissions.report.IReportPage;
import domain.web.pageobjects.pages.submissions.reportsubmission.IReportSubmissionPage;

import java.io.File;
import java.time.LocalDate;

import static data.enums.casesubmission.AttachmentType.ACKNOWLEDGEMENT;
import static data.enums.casesubmission.Status.COMPLETE;
import static data.enums.casesubmission.Status.SUBMITTED;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;


public class VerifyManualReportSubmission extends SubmissionsBaseFeature implements Feature {

    private CaseComponentModel caseModel;
    private IReportSubmissionPage page;
    private ReportModel reportModel;
    private String attachmentType;
    private File file;
    private LocalDate submittedDate;

    public VerifyManualReportSubmission(CaseComponentModel caseModel, ReportModel reportModel,
                                        AttachmentType attachmentType, File file, LocalDate submittedDate) {
        this.caseModel = caseModel;
        this.reportModel = reportModel;
        this.attachmentType = attachmentType.getAttachmentType();
        this.file = file;
        this.submittedDate = submittedDate;
    }

    @Override
    public void init() {
        page = openReportSubmissionPage();
    }

    @Override
    public void execute() {
        page
                .search()
                .expandSearchArea()
                .setCaseId(caseModel.getCaseNumber())
                .search()
                .reportSubmissionTableCases()
                .getCaseGrid(caseModel.getCaseNumber())
                .selectReport(getReportModelNew(reportModel));

        IManualSubmissionOverlay manualSubmissionOverlay = page.manualSubmit()
                .setAttachmentType(attachmentType)
                .fillDescription()
                .uploadFile(file)
                .verifySuccessUploadFile(file);

        if (!(file.getPath().contains(".xml") && attachmentType.equals(ACKNOWLEDGEMENT.getAttachmentType()))) {
            manualSubmissionOverlay.setSubmittedDate(submittedDate)
                    .setLateSubmissionJustification("Late Submission Justification");
        }
        manualSubmissionOverlay.save();

        openSubmissionTrackingPage()
                .search()
                .expandSearchArea()
                .setCaseId(caseModel.getCaseNumber())
                .search()
                .submissionTrackingTableCases()
                .getCaseGrid(caseModel.getCaseNumber())
                .openReport(getReportModelNew(reportModel))
                .verifyReportStatusWithWaits(SUBMITTED.getStatus());

    }
}


