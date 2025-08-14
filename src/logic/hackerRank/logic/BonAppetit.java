package logic.hackerRank.logic;

import java.util.List;

public class BonAppetit {

    public static void bonAppetit(List<Integer> bill, int k, int b) {
        int totalCost = 0;
        for (int i = 0; i < bill.size(); i++) {
            if (i != k) { // Excluimos el elemento que Anna no comió
                totalCost += bill.get(i);
            }
        }

        int annaShare = totalCost / 2;

        if (annaShare == b) {
            System.out.println("Bon Appetit");
        } else {
            System.out.println(b - annaShare);
        }
    }

    public static void bonAppetit2(List<Integer> bill, int k, int b) {
        int annaBill = 0;
        int brianBill =0;
        int size = bill.size();
        for(int i=0; i< size; i++){
            brianBill+= bill.get(i);
            annaBill += i==k ? 0: bill.get(i);
        }

        annaBill = annaBill / 2;
        brianBill = brianBill / 2;

        int result = b - annaBill;
        if(result ==0){
            System.out.println("Bon Appetit");
        }else{
            System.out.println(result);
        }
    }
}

//https://www.hackerrank.com/challenges/bon-appetit/problem?isFullScreen=true