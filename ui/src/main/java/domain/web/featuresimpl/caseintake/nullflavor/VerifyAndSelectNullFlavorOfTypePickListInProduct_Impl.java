package domain.web.featuresimpl.caseintake.nullflavor;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifyAndSelectNullFlavorOfTypePickListInProduct_Impl implements Feature {


    public VerifyAndSelectNullFlavorOfTypePickListInProduct_Impl(String label, List<String> nfValues, String nfValue) {
        this.label = label;
        this.nfValues = nfValues;
        this.nfValue = nfValue;

    }

    private String label;
    private String nfValue;
    private List<String> nfValues;

    @Override
    public void init() {
    }
    @Override
    public void execute() {

        UnifiedPageFactory.getProductFullViewEdit()
                .verifyAndSelectNFValues(label,nfValues,nfValue);

    }
}

