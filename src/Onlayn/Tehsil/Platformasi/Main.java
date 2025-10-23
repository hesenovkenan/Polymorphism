package Onlayn.Tehsil.Platformasi;

public class Main {
    public static void main(String[] args) {
       // Course [] courses = {new HistoryCourse(), new MathCourse(), new ProgrammingCourse()};

       // for (Course course : courses) {
        //    course.startLesson();
        //}


                Course[] courses = {
                        new MathCourse(),
                        new HistoryCourse(),
                        new ProgrammingCourse()
                };

                for (Course course : courses) {
                    course.startLesson();
                }
            }
        }




