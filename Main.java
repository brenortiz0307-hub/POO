import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int rc,ri,rb,puntaje;
        String xx;
        xx="resultado";
        
        System.out.println("ingrese respuestas correctas");
        rc=sc.nextInt();
        
        System.out.println("ingrese respuestas incorrectas");
        ri=sc.nextInt();
        
        
        System.out.println("ingrese respuestas en blanco");
        rb=sc.nextInt();
        
        puntaje=(rc*4)+(ri*-1)+(rb*0);
        System.out.println(xx+puntaje);
    }
}
