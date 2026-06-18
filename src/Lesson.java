public class Lesson {

    private String lessonName;
    private int credit;
    private int vize;
    private int finall;

    public Lesson(String lessonName,
                  int credit,
                  int vize,
                  int finall) {

        this.lessonName = lessonName;
        this.credit = credit;
        this.vize = vize;
        this.finall = finall;
    }

    public double calculateGrade() {
        return vize * 0.4 + finall * 0.6;
    }

    public void showInfo() {

        System.out.println("Ders: " + lessonName);
        System.out.println("Kredi: " + credit);
        System.out.println("Vize: " + vize);
        System.out.println("Final: " + finall);
        System.out.println("Ortalama: " + calculateGrade());
    }

    public int getCredit() {
        return credit;
    }

    public double getGrade() {
        return calculateGrade();
    }

    public String getLessonName() {
        return lessonName;
    }
    public int getVize() {
        return vize;
    }

    public int getFinall() {
        return finall;
    }
}