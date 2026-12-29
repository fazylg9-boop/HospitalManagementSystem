public class Person {
    protected int id;
    private String name = "Unknown";
    private int age = 0;
    private static int idGenerator = 1;

    public Person() {
        id = idGenerator++;
    }

    public Person(String name, int age) {
        id = idGenerator++;
        setName(name);
        setAge(age);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }

    public final void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name.strip();
        }
    }

    public final void setAge(int age) {
        if (age >= 0 && age <= 120) {
            this.age = age;
        }
    }

    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}