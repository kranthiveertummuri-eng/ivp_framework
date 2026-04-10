package domain.web.featuresimpl.caseprocessing.localmanagement;

import data.dto.LocalPackageFieldsBooleanDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.JavaScriptFunction;

import java.util.Objects;

public class VerifyLocalPackageFieldsEnabledFeature implements Feature {

    private final LocalPackageFieldsBooleanDto localPackageFieldsBooleanDto;
    public VerifyLocalPackageFieldsEnabledFeature(LocalPackageFieldsBooleanDto localPackageFieldsBooleanDto) {

        this.localPackageFieldsBooleanDto = localPackageFieldsBooleanDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getLocalPacketView()
                .clickEditButton()
                .verifyFieldsAreEnabled(localPackageFieldsBooleanDto)
                .clickCancelButton();
    }
}
