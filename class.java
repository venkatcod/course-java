class calculator{
    //public static void main(String... args)
    
    int sub(int n1,int n2){
        
        int r=n1+n2;
        return r;
    }
}
class Main {
    public static void main(String[] args) {
        int num1=4;
        int num2=5;
        calculator calc= new calculator();
       int result= calc.sub(num1,num2);
       // int result=num1+num2;
        System.out.println(result);
    }
}