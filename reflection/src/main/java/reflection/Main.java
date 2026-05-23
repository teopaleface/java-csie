package reflection;

public class Main {
    public static void main(String[] args) throws ReflectiveOperationException {
        Class<Student> studentClass = Student.class;

        System.out.println("Class information");
        ReflectionUtils.printClassInformation(studentClass);

        System.out.println();
        System.out.println("Declared fields");
        ReflectionUtils.printDeclaredFields(studentClass);

        System.out.println();
        System.out.println("Declared methods");
        ReflectionUtils.printDeclaredMethods(studentClass);

        System.out.println();
        Student defaultStudent = (Student) ReflectionUtils.createWithNoArgumentConstructor(studentClass);
        System.out.println("No-argument constructor: " + defaultStudent);

        System.out.println();
        ReflectionUtils.callPublicMethod(defaultStudent, "sayHello");

        System.out.println();
        System.out.println("Private name field: " + ReflectionUtils.readPrivateField(defaultStudent, "name"));
        ReflectionUtils.updatePrivateField(defaultStudent, "name", "Ana");
        System.out.println("Updated private name field: " + ReflectionUtils.readPrivateField(defaultStudent, "name"));

        System.out.println();
        System.out.println("Private method result: " + ReflectionUtils.callPrivateMethod(defaultStudent, "getSecretCode"));

        System.out.println();
        Student student1 = (Student) ReflectionUtils.createWithConstructor(studentClass);
        Student student2 = (Student) ReflectionUtils.createWithConstructor(studentClass, "Maria");
        Student student3 = (Student) ReflectionUtils.createWithConstructor(studentClass, "Ion", 21);
        System.out.println(student1);
        System.out.println(student2);
        System.out.println(student3);

        System.out.println();
        ReflectionUtils.inspect(student3);

        System.out.println();
        System.out.println(ReflectionUtils.toJson(student3));

        System.out.println();
        Student csvStudent = ReflectionUtils.fromCsv(studentClass, "name,age", "Ana,20");
        System.out.println(csvStudent);
    }
}
