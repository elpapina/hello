import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws IOException {
        Reader r = new StringReader("Алексей 3000\nДмитрий 9000\nАлексей 7000");
        getSalesMap(r);
    }
    static Map<String, Long> salesMap = new HashMap<>();

    public static Map<String, Long> getSalesMap(Reader reader) throws IOException {
        BufferedReader br = new BufferedReader(reader);
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(" ");
            String k = parts[0];
            Long v = Long.parseLong(parts[1]);
            salesMap.merge(k, v, Long::sum);
        }
        System.out.println(salesMap);
        return salesMap;
    }
}



