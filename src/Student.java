public class Student {

    private String studentName;

    public Student(String studentName) {
        this.studentName = studentName;
    }

    public void showStudentInfo() {
        System.out.println("Öğrenci: " + studentName);
    }

    public double calculateGPA(Lesson[] lessons) {

        double totalPoints = 0;
        int totalCredits = 0;

        for (int i = 0; i < lessons.length; i++) {

            totalPoints +=
                    lessons[i].getGrade()
                            * lessons[i].getCredit();

            totalCredits +=
                    lessons[i].getCredit();
        }

        return totalPoints / totalCredits;
    }
}