package domain.web.page_objects_unified.overlays;

public interface IToasterOverlay {
    IToasterOverlay verifyToasterTitle(String title);

    IToasterOverlay verifyToasterMessage(String message);

    IToasterOverlay closeToaster();
}
