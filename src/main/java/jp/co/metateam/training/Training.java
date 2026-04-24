package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
               int lastYear = 10;
               int N = 30;
               int weight = N - lastYear;

               System.out.println(weight);

        // 問2
              int n = 50;
              int m =3;
              int p = 10;

              int cards = n - (m * p);
              System.out.println(cards);

   
        // 問3
              String[] words = {"book","pen","car","computer",};
           
           for (int j = 0; j < words.length - 1; j++) {
           for (int i = 0; i < words.length - 1; i++) {
               if (words[i].length() > words[i + 1].length()) {
                   String temp = words[i];
                   words[i] = words[i + 1];
                   words[i + 1] = temp;
               }
           }
       }
       
       int difference = words[words.length - 1].length() - words[0].length();
       System.out.println(difference);
            
                
    }
}

