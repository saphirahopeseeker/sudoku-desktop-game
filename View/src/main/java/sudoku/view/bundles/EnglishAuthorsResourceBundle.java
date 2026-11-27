package sudoku.view.bundles;

import java.util.ListResourceBundle;

public class EnglishAuthorsResourceBundle extends ListResourceBundle {

    @Override
    protected Object[][] getContents() {
        return new Object[][] {
                { "university", "Lodz University of Technology | Compiled by a UofM Student" },
                { "247026", "Oskar Kacprzak | Compiled by Cubes" },
                { "247027", "Wojciech Kapica | Compiled by Cubes" },
        };

    }
}
