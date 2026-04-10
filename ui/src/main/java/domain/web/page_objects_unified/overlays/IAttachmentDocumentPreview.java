package domain.web.page_objects_unified.overlays;

import domain.web.page_objects_unified.pages.IAttachmentFullView;

public interface IAttachmentDocumentPreview {
    IAttachmentFullView verifyIfDocumentPreviewIsAvailable(boolean shouldBeAvailable);

    IAttachmentFullView verifyIfPreviewIsAvailable(boolean actualAvailable, boolean expectedAvailable);
}
