/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package programaciónii_22_1_26;

/**
 *
 * @author andres
 */
public class FuncionesRecursivas {
    static int sumaUP(int num){
        if (num>=1)
            return sumaUP(num-1)+num;    
        return 0;
    }
    
    static int sumaDOWN(int num){
        return sumaDOWN(num,0);
    }
   private static int sumaDOWN(int num, int suma){
        if(num>=1)
            return sumaDOWN(num-1,suma+num);
        return suma;
    }
}
