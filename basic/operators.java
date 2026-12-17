package basic;
public class operators {

    /* ejemplos simples con operadores de java */
    /* aritméticos */
    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        int sum = a + b;
        System.out.println(sum);

        int rest = a - b;
        System.out.println(rest);

        int mult = a * b;
        System.out.println(mult);

        int div = a / b;
        System.out.println(div);

        int mod = a % b;
        System.out.println(mod);

        /*Asignación */

        a=b;
        System.out.println(a);
        a+=b;
        System.out.println(a);
        a-=b;
        System.out.println(a);
        a*=b;
        System.out.println(a);
        a/=b;
        System.out.println(a);


/*Comparación */  
        System.out.println(a==b);
        System.out.println(a!=b);
        System.out.println(a>b);
        System.out.println(a<b);
        System.out.println(a>=b);
        System.out.println(a<=b);
        
 /*Lógicos */       
 /*y*/ 
        System.out.println(true && true);
        System.out.println(true && false);
        boolean leftFalse = false;
        boolean rightTrue = true;
        System.out.println(leftFalse && rightTrue);
        System.out.println(5 < 10 && 10 > 5);

    /*o*/
        boolean leftFalse2 = false;
        boolean rightTrue2 = true;
        System.out.println(leftFalse2 || rightTrue2);   
        boolean leftTrue4 = true;  
        System.out.println(a > b || b > a);
        System.out.println(leftTrue4 || false);
        System.out.println(false || false);
/*not*/
         System.out.println(!(5<10));

/*unario */
        int c = 5;
        c++;
        System.out.println(c);
        c--;
        System.out.println(c);
        c=-c;
        System.out.println(c);

 }
}      