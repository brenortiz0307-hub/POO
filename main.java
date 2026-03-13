import java.util.Scanner;
public class main {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int ne,pg,pe,pp,puntaje;
        String xx;
        xx="resultado";
        
        System.out.println("ingrese nombre del equipo");
        ne=sc.nextInt();
        
         System.out.println("ingrese el numero de partidos ganados");
        pg=sc.nextInt();
        
         System.out.println("ingrese el numero de partidos empatados");
        pe=sc.nextInt();
        
         System.out.println("ingrese el numero de partidos perdidos");
        pp=sc.nextInt();
        
        puntaje= (pg*3)+(pe*1)+(pp*0);
        System.out.println(xx+puntaje);
    }
}
