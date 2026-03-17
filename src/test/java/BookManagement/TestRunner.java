package BookManagement;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestRunner {

    @Test(dataProvider = "BookData")
    public void manageBooks(String isbn, String aisle) {

        AddBook add = new AddBook();
        GetBookDetails get = new GetBookDetails();
        DeleteBook delete = new DeleteBook();

        String id = add.addBook(isbn, aisle);
        get.getBook(id);
        delete.deleteBook(id);
    }

    @DataProvider(name = "BookData")
    public Object[][] getBookData() {
        return new Object[][] {
                {"JSJ", "453"},
                {"KMS", "786"},
                {"KLA", "459"}
        };
    }
}