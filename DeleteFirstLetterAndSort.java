import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public List<String> processNames(List<String> names) {
    List<String> result = new ArrayList<>();
    for (String name : names) {
        if (name != null && name.length() > 0) {
            result.add(name.substring(1));
        }
    }
    Collections.sort(result);
    return result;
}
