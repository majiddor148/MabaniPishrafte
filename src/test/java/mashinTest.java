import org.junit.jupiter.api.Test;

public class mashinTest {
  

   class Mashin{
       boolean ayaMashinRoshanAst;
       boolean ayadarMashinBazAst;
       double toul;
       double arz;
       String mark;

       void roshan(){
           System.out.println("mashin roshan ast");
            ayaMashinRoshanAst=true;
       }
       void khamosh(){
           System.out.println("mashin khamosh ast");
           ayaMashinRoshanAst=false;
       }
       void bazKardnDar(){
           System.out.println("dar baz ast");
           ayadarMashinBazAst=true;
       }
       void bastanDar(){
           System.out.println("dar baste ast");
           ayadarMashinBazAst=false;
       }
       void harekat(){
           if (!ayadarMashinBazAst && ayaMashinRoshanAst){
               System.out.println("mashin dar hale harekat ast");
           }else {
               System.out.println("mashin park ast");
           }
       }

   }
}
