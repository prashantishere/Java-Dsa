package Objects;

 class Student {
     String name;
     int rollno;  // this are instance variable becoz they belong to class no the object
     long marks;
 }

 class Teacher {
     String name;
     int rollno;
     long marks;

 }


public class objbasic {
    static void main() {
//        int nums[];
//        nums.name =
//        for(int ele: nums){
//            System.out.println(ele);
//        }

        Student  s1 = new Student();
        s1.name = "prashant";
        s1.rollno = 15;
        s1.marks = 56;

        Student  s2 = new Student();
        s2.name = "sahil";
        s2.rollno = 145;
        s2.marks = 96;

        Student  s3 = new Student();
        s3.name = "rounit";
        s3.rollno = 123;
        s3.marks = 56;


        Student students[] = new Student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;   // we are assigning to the object to the arr array


        Teacher t1 = new Teacher();
        t1.name = "karan";
        t1.rollno = 15;
        t1.marks = 56;
        System.out.println(students[0].name );
        System.out.println(t1.name );
        System.out.println(students[1].name );
        System.out.println(students[2].name );
        System.out.println(students[0].rollno);

  //      System.out.println(s1.name +":" + s1.rollno);  // this is used to manually print value single

//        for(int i=0; i<3; i++){
//            System.out.println(students[i].name + ":" + students[i].rollno);
//        }  // this is used to print all value

        //--------------Enhanced foreach loop -----
               //  practice more question when you work on dbms then it very imp to retrieve data
//        for(Student std : students)
//        {
//            System.out.println(std.name +":" + std.marks);
//        }

        //StringBuffer sb = new StringBuffer(" ");

       // sb = "prashant";
//        sb.append("prashant");
//       StringBuffer reverse =  sb.reverse();
//        System.out.println(reverse);

    }
}
