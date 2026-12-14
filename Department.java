
package medicare;

public class Department {

    private String id;
    private String name;
    private String headDoctor;

    public Department(String id, String name, String headDoctor) {
        this.id = id;
        this.name = name;
        this.headDoctor = headDoctor;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getHeadDoctor() {
        return headDoctor;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | Head: " + headDoctor;
    }
}
