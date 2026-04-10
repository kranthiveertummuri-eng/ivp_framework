package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import data.picklists.CodingStatus;
import data.enums.caseintake.ItemsCategory;
import data.models.sfobjects.RecordModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IProductOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.assertj.core.api.Assertions;
import repository.codings.ConsumerCodingDataRepo;

import java.util.List;
import java.util.Objects;

import static data.picklists.CodingStatus.*;
import static utils.JavaScriptFunction.waitForHTML;

public class VerifyProductComponentFieldsFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel intakeModel;
    private final ProductComponentModel productModel;
    private final ConsumerCodingDataRepo consumerCodingDataRepo;
    private IIntakeItemRecordPage page;

    public VerifyProductComponentFieldsFeature(InboxComponentModel intakeModel, ProductComponentModel productModel) {
        this.intakeModel = intakeModel;
        this.productModel = productModel;
        this.consumerCodingDataRepo = new ConsumerCodingDataRepo();
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, intakeModel);
    }

    @Override
    public void execute() {
        waitForHTML();
        IProductOverlay productOverlay = page.getProductComponent()
                .editRow(productModel.getProductName() != null
                        ? productModel.getProductName()
                        : productModel.getProductNameAsReported());
        if (Objects.nonNull(productModel.getProductIndicator()))
            productOverlay.verifyProductIndicator(productModel.getProductIndicator());
        if (Objects.nonNull(productModel.getProductIdentifier()))
            productOverlay.verifyProductIdentifier(productModel.getProductIdentifier().getLabelLocalized());
        if (Objects.nonNull(productModel.getProductType()))
            productOverlay.verifyProductType(productModel.getProductType());
        if (Objects.nonNull(productModel.getProductNameAsReported()))
            productOverlay.verifyProductNameAsReported(productModel.getProductNameAsReported());
        if (Objects.nonNull(productModel.getProductName()))
            productOverlay.verifyProductName(productModel.getProductName());
        if (Objects.nonNull(productModel.getGenericName()))
            productOverlay.verifyGenericName(productModel.getGenericName());
        if (Objects.nonNull(productModel.getCodingStatus()) || Objects.nonNull(productModel.getEncoding()))
            verifyBackendCodingRelatedFields();
        if (Objects.nonNull(productModel.getFirstDose())) {
            productOverlay.verifyFirstDose(productModel.getFirstDose());
        }

        if (productModel.getProductNameAsReported().isBlank()) {
            productOverlay.verifyProductWarningDisplayed("'Product Name' has not been coded with WHODrug or been selected from the Company Product Dictionary.", true);
            productOverlay.verifyProductWarningDisplayed("Drug Authorization Country is blank.", true);
            productOverlay.verifyProductWarningDisplayed("Product is not coded.", true);
        }
        productOverlay.cancel();
    }

    private List<CodingStatus> getUnsuccessfulCodingStatuses() {
        return List.of(ERROR, NOT_FOUND, MULTIPLE_FOUND, NOT_STARTED);
    }

    private void verifyBackendCodingRelatedFields() {
        waitForHTML();
        RecordModel codedRecord = getBackendCodingRelatedFields(intakeModel.getId());
        if (Objects.nonNull(productModel.getCodingStatus()))
            Assertions.assertThat(productModel.getCodingStatus().name()).isEqualTo(codedRecord.getCodingStatus());
        if (Objects.nonNull(productModel.getEncoding()))
            Assertions.assertThat(productModel.getEncoding().getName()).isEqualTo(codedRecord.getEncoding());
    }

    private RecordModel getBackendCodingRelatedFields(String intakeId) {
        List<CodingStatus> finalCodingStatuses = List.of(CODED, MULTIPLE_FOUND, NOT_FOUND, ERROR);
        RecordModel codedRecord = consumerCodingDataRepo.getProductCodingRelatedBackendFields(intakeId);
        if (finalCodingStatuses.contains(productModel.getCodingStatus())) {
            for (int i = 0; i < 3; i++) {
                if (!finalCodingStatuses.contains(CodingStatus.valueOf(codedRecord.getCodingStatus()))) {
                    Selenide.sleep(3000);
                    codedRecord = consumerCodingDataRepo.getProductCodingRelatedBackendFields(intakeId);
                } else
                    break;
            }
        }
        return codedRecord;
    }
}
