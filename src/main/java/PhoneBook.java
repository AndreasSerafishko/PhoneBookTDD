import java.util.*;

public class PhoneBook {
    private final Map<String, String> nameToPhone = new TreeMap<>();
    private final Map<String, String> phoneToName = new HashMap<>();

    public int add(String name, String phone) {
        if (nameToPhone.containsKey(name)) {
            return nameToPhone.size();
        }
        nameToPhone.put(name, phone);
        phoneToName.put(phone, name);
        return nameToPhone.size();
    }

    public String findByNumber(String phone) {
        return phoneToName.get(phone);
    }

    public String findByName(String name) {
        return nameToPhone.get(name);
    }

    public String printAllNames() {
        return String.join(", ", nameToPhone.keySet());
    }
}
