package domain.web.pageobjects.overlays.submissions.approvalRequired;

import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;


public interface IRejectionOverlay {

    IReportSchedulerCaseList cancel();

    IReportSchedulerCaseList save();

    IRejectionOverlay addComment(String comment);

    IRejectionOverlay verifyCommentIsEmpty();

    IRejectionOverlay verifyCommentSectionIsVisible();
}
