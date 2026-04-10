package domain.web.page_objects_unified.overlays;

import data.picklists.DeleteJustificationSnowflake;
import domain.web.page_objects_unified.pages.ICaseDetails;

import java.util.List;

public interface IDeleteAttachmentJustificationOverlay {

    IDeleteAttachmentJustificationOverlay selectJustification(String justification);

    IDeleteAttachmentJustificationOverlay fillDeleteOtherComment(String justification);

    ICaseDetails clickSave();

    ICaseDetails clickCancel();

    IDeleteAttachmentJustificationOverlay verifyInvalidReasons(List<DeleteJustificationSnowflake> deleteReasonList);
}
