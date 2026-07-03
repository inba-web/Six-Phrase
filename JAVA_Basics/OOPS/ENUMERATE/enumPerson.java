package OOPS.ENUMERATE;

enum Person {
    RAM(20, "Coimbatore"),
    JOHN(15, "Erode");

    int age;
    String city;

    Person(int age, String city) {
        this.age = age;
        this.city = city;
    }

    public int getAge() {
        return age;
    }

    public String getCity() {
        return city;
    }
}
