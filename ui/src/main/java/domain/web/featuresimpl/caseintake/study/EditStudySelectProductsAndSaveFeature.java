package domain.web.featuresimpl.caseintake.study;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.ArrayList;
import java.util.List;

public class EditStudySelectProductsAndSaveFeature implements Feature {

    private final String protocolId;
    private final List<String> productsToAdd;
    private final List<String> productsToRemove = new ArrayList<>();

    public EditStudySelectProductsAndSaveFeature(String protocolId, List<String> productsToAdd) {
        this.protocolId = protocolId;
        this.productsToAdd = productsToAdd;
    }

    public EditStudySelectProductsAndSaveFeature(String protocolId, List<String> productsToAdd, List<String> productsToRemove) {
        this.protocolId = protocolId;
        this.productsToAdd = productsToAdd;
        this.productsToRemove.addAll(productsToRemove);
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickStudyEditIcon(protocolId);
        UnifiedPageFactory.getStudyOverlay()
                .selectStudyProducts(productsToAdd)
                .addProduct()
                .removeStudyProducts(productsToRemove)
                .clickSaveButton();
    }
}

