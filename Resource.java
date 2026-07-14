package machine;

import java.util.Locale;

public enum Resource {
    CUPS, WATER, MILK, BEANS, ALL;

    @Override
    public String toString() {
        return name().toLowerCase(Locale.ROOT);
    }
}
