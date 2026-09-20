package Exams.Midterm.SpecialExams;

public class LabCourse extends CollegeCourse{
    
    public LabCourse(String department, int courseNum, double credits) {
        
        super(department, courseNum, credits);
        this.fee = (credits * 1000) + 500;
    }
    
    @Override
    void display() {
        super.display();
    }
}