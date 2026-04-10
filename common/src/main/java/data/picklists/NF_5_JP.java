package data.picklists;

import utils.LocalizationUtils;

public enum NF_5_JP {


    VALUE_1(LocalizationUtils.translate("NF Picklist 5 Value 1")),
    VALUE_2(LocalizationUtils.translate("NF Picklist 5 Value 2")),
    VALUE_3(LocalizationUtils.translate("NF Picklist 5 Value 3"));

    private final String value;

    NF_5_JP(String value)
    {
        this.value = value;
    }

   public String getText()
    {
        return this.value;
    }


}
