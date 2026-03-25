import java.util.Map;

public class BookAdapter {

    public static Book fromJson(Map<String, Object> data) {
        String title = (String) data.get("bookTitle");
        return new Book(title);
    }
}