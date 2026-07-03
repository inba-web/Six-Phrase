public class Encapsulation {

    public static class Student{
        private String name;
        private int age;

        public void setName(String name){
            if(name.length() > 0 ){
                this.name = name;
            }else{
                System.out.println("Name Must Not Be Empty");
            }
        }

        public String getname(){
            return this.name;
        }

        public void setAge(int age){
            if(age > 0){
                this.age = age;
            }else{
                System.out.println("Age Greater Than 1");
            }
        }

        public int getAge(){
            return this.age;
        }

    }
    
    public static void main(String[] args) {
        Student obj = new Student();
        obj.setAge(18);
        obj.setName("INBA"); 

        System.out.println(obj.getname());
        System.out.println(obj.getAge());
    }
}