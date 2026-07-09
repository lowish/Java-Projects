
import java.text.DecimalFormat;

class student {
    static DecimalFormat df = new DecimalFormat("#,##0.00");
    private int sno;
    private String name;
    private int units;
    private String course;
    final double MISC = 11879.60;

    //CONSTRUCTOR1
    student(){
       this.sno = 20102010;
       this.name = "Kardo Dalisay";
       this.course = "WEDDEV";
       this.units = 24;
    }
    //CONSTRUCTOR2
    student(String name){
       this.sno = 20102010;
       this.name = name;
       this.course = "WEDDEV";
       this.units = 24;
    }
    //CONSTRUCTORS3
    student(int sno, String name, String course, int units){
       this.sno = sno;
       this.name = name;
       this.course = course;
       this.units = units; 
    }

    double tutionRate(){
        double TF=0;

        if(course.equalsIgnoreCase("CS"))
            TF = 1400;
        else if(course.equalsIgnoreCase("EMC"))
            TF = 2000;

        else if(course.equalsIgnoreCase("NETAD"))
            TF = 1600;
        
        else if(course.equalsIgnoreCase("WEBDEV"))
            TF = 1500;

        else if(course.equalsIgnoreCase("CYB"))
            TF = 2500;
        else
            TF = 0;
        return TF; 
        
    }
    double compute(){
        double TTF = units * tutionRate() + MISC;
        return TTF;

    }

    void display(){
        System.out.println("Displaying Student Details");
        System.out.println("Student No : " + sno);
        System.out.println("Course : " + course);
        System.out.println("Per unit Tution : Php " + df.format(tutionRate()));
        System.out.println("Total Tuition Fee with MISC Fees : Php " + compute());
    }
}
