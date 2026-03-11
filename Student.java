class Student {
    int id;
    String name;
    double marks;
    String course;

    Student(int id, String name, double marks, String course) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.course = course;
    }

    void display() {
        System.out.println(id + " | " + name + " | " + marks + " | " + course);
    }
}