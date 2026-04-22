error id: file:///C:/Users/Akilaandeswari%20K/Desktop/DEV_JAVA/src/Mini%20Projects/RiverEcosystem_MP/Student.java
file:///C:/Users/Akilaandeswari%20K/Desktop/DEV_JAVA/src/Mini%20Projects/RiverEcosystem_MP/Student.java
### com.thoughtworks.qdox.parser.ParseException: syntax error @[120,19]

error in qdox parser
file content:
```java
offset: 3305
uri: file:///C:/Users/Akilaandeswari%20K/Desktop/DEV_JAVA/src/Mini%20Projects/RiverEcosystem_MP/Student.java
text:
```scala
// Node Class
import java.util.Scanner;

public class Student {
    String name;
    int age;
    int rollNo;
    String section;
    String phoneNo;
    double marks;
    String emailId;
    Student next;

    Student(String name, int age, int rollNo, String section,
            String phoneNo, double marks, String emailId) {
        this.name = name;
        this.age = age;
        this.rollNo = rollNo;
        this.section = section;
        this.phoneNo = phoneNo;
        this.marks = marks;
        this.emailId = emailId;
        this.next = null;
    }
}

// Single Linked List Class
class StudentLinkedList {
    Student head = null;

    // Add Student
    public void addStudent(String name, int age, int rollNo, String section,
                           String phoneNo, double marks, String emailId) {

        Student newStudent = new Student(name, age, rollNo, section, phoneNo, marks, emailId);

        if (head == null) {
            head = newStudent;
        } else {
            Student temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newStudent;
        }

        System.out.println("Student Added Successfully.\n");
    }

    // Delete by Roll No
    public void deleteStudent(int rollNo) {
        if (head == null) {
            System.out.println("No records found.\n");
            return;
        }

        if (head.rollNo == rollNo) {
            head = head.next;
            System.out.println("Student Deleted Successfully.\n");
            return;
        }

        Student temp = head;
        while (temp.next != null && temp.next.rollNo != rollNo) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Student not found.\n");
        } else {
            temp.next = temp.next.next;
            System.out.println("Student Deleted Successfully.\n");
        }
    }

    // Search by Roll No
    public void searchStudent(int rollNo) {
        Student temp = head;

        while (temp != null) {
            if (temp.rollNo == rollNo) {
                System.out.println("Student Found:");
                displayStudent(temp);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Student not found.\n");
    }

    // Display One Student
    public void displayStudent(Student s) {
        System.out.println("Name      : " + s.name);
        System.out.println("Age       : " + s.age);
        System.out.println("Roll No   : " + s.rollNo);
        System.out.println("Section   : " + s.section);
        System.out.println("Phone No  : " + s.phoneNo);
        System.out.println("Marks     : " + s.marks);
        System.out.println("Email ID  : " + s.emailId);
        System.out.println();
    }

    // Display All Students
    public void displayAll() {
        if (head == null) {
            System.out.println("No records available.\n");
            return;
        }

        Student temp = head;
        while (temp != null) {
            displayStudent(temp);
            temp = temp.next;
        }
    }
}

// Main Class
    public static v@@oid main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentLinkedList list = new StudentLinkedList();

        int choice;

        do {
            System.out.println("===== STUDENT RECORD MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    System.out.print("Enter Roll No: ");
                    int rollNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Section: ");
                    String section = sc.nextLine();

                    System.out.print("Enter Phone No: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Enter Email ID: ");
                    String email = sc.nextLine();

                    list.addStudent(name, age, rollNo, section, phone, marks, email);
                    break;

                case 2:
                    System.out.print("Enter Roll No to Delete: ");
                    int delRoll = sc.nextInt();
                    list.deleteStudent(delRoll);
                    break;

                case 3:
                    System.out.print("Enter Roll No to Search: ");
                    int searchRoll = sc.nextInt();
                    list.searchStudent(searchRoll);
                    break;

                case 4:
                    list.displayAll();
                    break;

                case 5:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice.\n");
            }

        } while (choice != 5);

        sc.close();
    }


```

```



#### Error stacktrace:

```
com.thoughtworks.qdox.parser.impl.Parser.yyerror(Parser.java:2025)
	com.thoughtworks.qdox.parser.impl.Parser.yyparse(Parser.java:2147)
	com.thoughtworks.qdox.parser.impl.Parser.parse(Parser.java:2006)
	com.thoughtworks.qdox.library.SourceLibrary.parse(SourceLibrary.java:232)
	com.thoughtworks.qdox.library.SourceLibrary.parse(SourceLibrary.java:190)
	com.thoughtworks.qdox.library.SourceLibrary.addSource(SourceLibrary.java:94)
	com.thoughtworks.qdox.library.SourceLibrary.addSource(SourceLibrary.java:89)
	com.thoughtworks.qdox.library.SortedClassLibraryBuilder.addSource(SortedClassLibraryBuilder.java:162)
	com.thoughtworks.qdox.JavaProjectBuilder.addSource(JavaProjectBuilder.java:174)
	scala.meta.internal.mtags.JavaMtags.indexRoot(JavaMtags.scala:49)
	scala.meta.internal.metals.SemanticdbDefinition$.foreachWithReturnMtags(SemanticdbDefinition.scala:99)
	scala.meta.internal.metals.Indexer.indexSourceFile(Indexer.scala:560)
	scala.meta.internal.metals.Indexer.$anonfun$reindexWorkspaceSources$3(Indexer.scala:691)
	scala.meta.internal.metals.Indexer.$anonfun$reindexWorkspaceSources$3$adapted(Indexer.scala:688)
	scala.collection.IterableOnceOps.foreach(IterableOnce.scala:630)
	scala.collection.IterableOnceOps.foreach$(IterableOnce.scala:628)
	scala.collection.AbstractIterator.foreach(Iterator.scala:1313)
	scala.meta.internal.metals.Indexer.reindexWorkspaceSources(Indexer.scala:688)
	scala.meta.internal.metals.MetalsLspService.$anonfun$onChange$2(MetalsLspService.scala:940)
	scala.runtime.java8.JFunction0$mcV$sp.apply(JFunction0$mcV$sp.scala:18)
	scala.concurrent.Future$.$anonfun$apply$1(Future.scala:691)
	scala.concurrent.impl.Promise$Transformation.run(Promise.scala:500)
	java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1095)
	java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:619)
	java.base/java.lang.Thread.run(Thread.java:1447)
```
#### Short summary: 

QDox parse error in file:///C:/Users/Akilaandeswari%20K/Desktop/DEV_JAVA/src/Mini%20Projects/RiverEcosystem_MP/Student.java