package domain.web.pageobjects.overlays.caseintake;

import java.util.List;

public interface IRoutingCommentOverlay {

    IRoutingCommentOverlay save();

    IRoutingCommentOverlay typeComment(String comment);

    IRoutingCommentOverlay verifyAvailableTargetOptions(List<String> options);
    IRoutingCommentOverlay verifyTargetOptionsNotAvailable(List<String> options);

    IRoutingCommentOverlay verifySelectedToStage(String toStage);

    IRoutingCommentOverlay selectToStage(String toStage);

    IRoutingCommentOverlay verifyWarningMessage(String message);

    IRoutingCommentOverlay verifyToastMessageAfterRouting(String toastMsg);
}
