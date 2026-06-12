package sigmaDSA;

public class copyConstructor {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student(123);
        Student s3 = new Student("sumit");
        s3.marks[0]=80;
        s3.marks[1]=80;
        s3.marks[2]=80;

        Student cs2=new Student(s3);  //copy

        //although we already copy all in cs2 from s3 but still marks will at cs2 also changes as we change it from s3 because we copy reference of array in cs2 not exact value;
//        therefore if you want to dont't change in cs2 marks after changing s3 marks then you have to copy all the marks not just array
//        like start a for loop (where we make constructure where we take object as argument) and inside loop this.marks[i]=s.marks[i];isses saara marks copy ho jaega not just references;and that is called deep copy;
        s3.marks[1]=90;
        s3.name="arit";//here name will not changes in cs2 name because here name is already copied to cs2 that is sumit;
        cs2.roll = 321;
        System.out.println(cs2.name+cs2.roll);
        for(int i =0;i<3;i++){
            System.out.println(  cs2.marks[i]);
        }
    }
}

class Student{
    String name;
    int roll;
    int marks[];
    Student(){
        marks = new int[3];
        System.out.println("constructor called...");
    }
    Student(int roll){
        marks = new int[3];
        this.roll= roll;
    }
    Student(String name){
        marks = new int[3];
        this.name = name;
    }
    //copy of constructor as argument;
    Student(Student s){
        this.marks =s.marks;
        this.name = s.name;

    }

}
