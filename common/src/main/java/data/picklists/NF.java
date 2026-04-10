package data.picklists;

import utils.LocalizationUtils;

public enum NF {



    MASKED("Masked"),
    ASKU("Asked But Unknown"),
    NASK("Not Asked"),
    NI("No Information"),

    UNK("Unknown"),
    OTH("Other");

    private final String value;

    NF(String value)
    {
        this.value = value;
    }

   public String getText()
    {
        return this.value;
    }


}
