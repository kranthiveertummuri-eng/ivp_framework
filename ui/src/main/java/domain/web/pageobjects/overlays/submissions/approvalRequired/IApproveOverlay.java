package domain.web.pageobjects.overlays.submissions.approvalRequired;

import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;


public interface IApproveOverlay {

    IReportSchedulerCaseList cancel();

    IReportSchedulerCaseList save();

    IApproveOverlay addComment(String comment);

    IApproveOverlay verifyCommentIsEmpty();

    IApproveOverlay verifyCommentSectionVisible();
}
