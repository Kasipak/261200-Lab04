public class Main {
    public static void main(String[] args) {

        // Creates three HealthRecord objects
        HealthRecord student1 = new HealthRecord(170);
        HealthRecord student2 = new HealthRecord(180);
        HealthRecord student3 = new HealthRecord(160);

        // Displays each student's height
        System.out.println("Student 1: " + student1.getDetails());
        System.out.println("Student 2: " + student2.getDetails());
        System.out.println("Student 3: " + student3.getDetails());

        // Displays class statistics
        System.out.println("\n--- Class Details ---");
        HealthRecord.displayClassDetails();

        // Changes the height of student 2
        System.out.println("\n--- After Updating Student 2 ---");
        student2.setHeight(190);

        // Displays updated class statistics
        HealthRecord.displayClassDetails();
    }
    }

