public class Passenger {
    private String name;
    private int age;
    private String phone;

    public Passenger(String name, int age, String phone) {
        if (!isValidPhone(phone)) {
            throw new IllegalArgumentException("Invalid phone number: " + phone);
        }
        this.name = name;
        this.age = age;
        this.phone = phone;
    }

    // Valid = exactly 10 digits, starting with 6, 7, 8 or 9
    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("[6-9][0-9]{9}");
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return name + " (Age: " + age + ", Phone: " + phone + ")";
    }
}