/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lotterygame1;
import java.util.Random;

/**
 *
 * @author administrator
 */
public class LotteryGame1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("Lottery Game Example");
        ClassicGame takeLottery = new ClassicGame();
        takeLottery.playClassic(4); 
    }
}
