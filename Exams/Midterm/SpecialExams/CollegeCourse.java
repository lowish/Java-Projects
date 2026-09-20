package Exams.Midterm.SpecialExams;

class CollegeCourse{
    String department;
    int courseNum;
    double credits;
    double fee;
    
    CollegeCourse(String department, int courseNum, double credits) {
        this.department = department;
        this.courseNum = courseNum;
        this.credits = credits;
        this.fee = credits * 1000;
    }
    
    void display() {
        System.out.println("Department: " + department);
        System.out.println("Course Number: " + courseNum);
        System.out.printf("Credits: %.0f\n", credits);
        System.out.printf("Course Fee: Php %.1f\n", fee);
    }
}
