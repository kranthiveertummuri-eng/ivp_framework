package data.picklists;

import java.util.List;

public enum NullFlavor {


    NF_SET_1(List.of("No Information")),
    NF_SET_5(List.of("Masked","Asked But Unknown","Not Asked")),
    NF_SET_7(List.of("Masked","Not Asked","Unknown")),
    NF_SET_8(List.of("Asked But Unknown","Masked","Not Asked","No Information")),
    NF_SET_9(List.of("Unknown")),
    NF_SET_16(List.of("No Information","Unknown")),
    NF_SET_17(List.of("Asked But Unknown","Unknown","No Information"));

    private final List<String> value;

    NullFlavor(List<String> value)
    {
        this.value = value;
    }

   public List<String> getValues()
    {
        return this.value;
    }


}
