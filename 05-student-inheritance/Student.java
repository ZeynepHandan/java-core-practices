public abstract class Student {

    public static void main(String[] args) {
        Student s1=new Freshman();
        Student s2=new Sophomore();
        Student s3=new Junior();
        Student s4=new MastersStudent();

        double testNotu=82.0;

        System.out.println("Test notu:" + testNotu + "\n");

        check(s1,testNotu);
        check(s2,testNotu);
        check(s3,testNotu);
        check(s4,testNotu);
    }

        public static void check(Student s,double grade){
            String ogrenciTipi = s.getClass().getSimpleName();
            if(s.isSuccessful(grade)){
                System.out.println(ogrenciTipi + ":BAŞARILI");
            }
            else{
                System.out.println(ogrenciTipi + ":BAŞARISIZ");
            }
        }
    
    abstract boolean isSuccessful(double grade);

    public boolean isValid(double grade){
        return grade >= 0 && grade <= 100;
    }
}

abstract class UndergraduateStudent extends Student{}
abstract class GraduateStudent extends Student{
}

    class Freshman extends UndergraduateStudent{
        @Override
        boolean isSuccessful(double grade){
            if(!isValid(grade)) return false;
            
            return grade >= 60;
            
        }
    }
    class Sophomore extends UndergraduateStudent{
        @Override
        boolean isSuccessful(double grade) {
            if(!isValid(grade)) return false;

            return grade >= 65;
        }
    }
    class Junior extends UndergraduateStudent{

        @Override
        boolean isSuccessful(double grade) {
            if(!isValid(grade)) return false;

            return grade >= 75;
        }
    }
    class Senior extends UndergraduateStudent{

        @Override
        boolean isSuccessful(double grade) {
            if(!isValid(grade)) return false;

            return grade >= 80;
        } 
    }
    class MastersStudent extends GraduateStudent{

        @Override
        boolean isSuccessful(double grade) {
            if(!isValid(grade)) return false;

            return grade >= 85;
        }
    }
    class DoctoralStudent extends GraduateStudent{

        @Override
        boolean isSuccessful(double grade) {
            if(!isValid(grade)) return false;

            return grade >= 90;
        }
        
    }
