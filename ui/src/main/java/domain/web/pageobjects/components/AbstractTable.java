package domain.web.pageobjects.components;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.ElementsCollection;
import org.assertj.core.api.Assertions;
import utils.WaitUtils;

import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class AbstractTable extends AbstractComponent {

    protected void verifyStringSorting(List<String> list, Sorting sort) {
        if (sort.equals(Sorting.ASC)) {

            List<String> sorted = new ArrayList<>(list);
            Collections.sort(sorted);

            Assertions.assertThat(list)
                    .describedAs("Column ordering is not ascending")
                    .isEqualTo(sorted);

        } else {
            List<String> sorted = new ArrayList<>(list);
            sorted.sort(Collections.reverseOrder());

            Assertions.assertThat(list)
                    .describedAs("Column ordering is not descending")
                    .isEqualTo(sorted);
        }
    }

    protected void verifyIntegerSorting(List<Integer> list, Sorting sort) {
        if (sort.equals(Sorting.ASC)) {
            List<Integer> sorted = new ArrayList<>(list);
            Collections.sort(sorted);

            Assertions.assertThat(list)
                    .describedAs("Column ordering is not ascending")
                    .isEqualTo(sorted);

        } else {
            List<Integer> sorted = new ArrayList<>(list);
            sorted.sort(Collections.reverseOrder());

            Assertions.assertThat(list)
                    .describedAs("Column ordering is not descending")
                    .isEqualTo(sorted);
        }
    }

    protected void verifyLocalDateSorting(List<LocalDate> list, Sorting sort) {
        if (sort.equals(Sorting.ASC)) {
            List<LocalDate> sorted = new ArrayList<>(list);
            Collections.sort(sorted);

            Assertions.assertThat(list)
                    .describedAs("Column ordering is not ascending")
                    .isEqualTo(sorted);

        } else {
            List<LocalDate> sorted = new ArrayList<>(list);
            sorted.sort(Collections.reverseOrder());

            Assertions.assertThat(list)
                    .describedAs("Column ordering is not descending")
                    .isEqualTo(sorted);
        }
    }

    protected void verifyTableColor(ElementsCollection element, String color) {
        WaitUtils.until(Duration.ofMillis(Configuration.timeout), Duration.ofMillis(200), () ->
                element.forEach(c -> Assertions.assertThat(c.closest("lightning-primitive-cell-factory").parent().getCssValue("background-color"))
                        .describedAs("Table cells color is not: " + color)
                        .isEqualTo(color)
                ));
    }

    public enum Sorting {
        ASC, DESC
    }
}