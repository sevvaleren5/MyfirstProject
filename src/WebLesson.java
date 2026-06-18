public class WebLesson extends Lesson {

    public WebLesson(int vize, int finall) {
        super("Web Tasarımının Temelleri",
                3,
                vize,
                finall);
    }

    @Override
    public double calculateGrade() {

        return getVize() * 0.4 + getFinall() * 0.6;
    }
}