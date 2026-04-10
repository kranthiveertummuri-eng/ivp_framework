package utils.wsc.api_query;

import data.sobjectfields.RefArchiveJustificationIntakeFields;
import data.enums.AppUser;
import utils.wsc.WSC;


public class RefArchiveJustificationIntakeQuery implements IRefArchiveJustificationIntakeQuery {
    @Override
    public String getIdByJustificationEn(String genderEn, AppUser user) {
        String query = "SELECT " + RefArchiveJustificationIntakeFields.ID.getName() + " FROM " + RefArchiveJustificationIntakeFields.REF_ARCHIVE_JUSTIFICATION_INTAKE
                + " WHERE " + RefArchiveJustificationIntakeFields.JUSTIFICATION_EN.getName() + " = '" + genderEn + "'";
        return WSC.queryAsUserCached(query, user)[0].getId();
    }

}
