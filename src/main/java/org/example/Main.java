package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void main() {
        char[] letter = {'A','B','C','D','E','F','G','J'};
            int size = 8;
        for (int i = 1; i <= size; i++){
            System.out.print(i+" ");

        }
        System.out.println();

        for (int i = 0; i < size;i++){
            for( int j = 0;j < size;j++){
                if ((i+j) % 2 ==0){
                    System.out.print("W ");
                }else{
                    System.out.print("B ");
                }
            }
            System.out.println("  "+ letter[0]++);
        }




        }
    }

