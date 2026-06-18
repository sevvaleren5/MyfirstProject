void main() {

    Student student = new Student("Şevçay");

    Lesson[] lessons = new Lesson[9];

    lessons[0] = new Lesson(
            "Atatürk İlkeleri ve İnkılap Tarihi II",
            2,
            84,
            100);

    lessons[1] = new Lesson(
            "Türk Dili II",
            2,
            75,
            85);

    lessons[2] = new Lesson(
            "Ofis Yazılımları",
            3,
            94,
            95);

    lessons[3] = new Lesson(
            "İş Sağlığı ve Güvenliği",
            3,
            100,
            90);

    lessons[4] = new Lesson(
            "Bilgisayar Donanımı",
            3,
            54,
            70);

    lessons[5] = new Lesson(
            "Web Tasarımının Temelleri",
            3,
            90,
            85);

    lessons[6] = new Lesson(
            "Nesne Tabanlı Programlama",
            4,
            80,
            90);

    lessons[7] = new Lesson(
            "Veri Tabanı II",
            5,
            90,
            80);

    lessons[8] = new Lesson(
            "Kalite Yönetim Sistemleri",
            3,
            95,
            90);

    student.showStudentInfo();

    System.out.println();

    for (int i = 0; i < lessons.length; i++) {

        lessons[i].showInfo();

        System.out.println("-------------------");
    }
    System.out.println();

    System.out.println(
            "Dönem Ortalaması: "
                    + student.calculateGPA(lessons));
}