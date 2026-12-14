
package medicare;

public abstract class Person {

    protected String id, name, phone;

    public Person(String id, String name, String phone) {

        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public abstract String getRole();
}
