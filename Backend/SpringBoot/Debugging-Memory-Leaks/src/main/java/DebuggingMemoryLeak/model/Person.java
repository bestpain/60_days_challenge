package DebuggingMemoryLeak.model;

public class Person {
    static int idCounter = 1;
    int id;
    String name;
    byte[] photo;

    public Person(String name, byte[] photo) {
        id = idCounter++;
        this.name = name;
        this.photo = photo;
    }

    public int getId() {
        return id;
    }

    public byte[] getPhoto() {
        return photo;
    }
}
