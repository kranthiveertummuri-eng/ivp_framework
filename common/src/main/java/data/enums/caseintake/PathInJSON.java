package data.enums.caseintake;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum PathInJSON {

    CSR_PRODUCT("csr_product"),
    CSR_REACTION("csr_reaction"),
    CSR_REPORTER("csr_reporter"),
    CSR_DRUG_DOSAGE("csr_prod_drug_dosage");

    private final String path;
}
