import java.util.Arrays;
import java.util.SortedMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String[] colour;
        colour = new String[]{"black", "purple", "yellow", "green", "blue", "white", "brown"};
        System.out.println();
        for (String colourName : colour) {

            System.out.println( colourName);
        }
/// ///// muqayise ucun defolt olaraq birinci deyeri goturub muqayise edirik
      int[] numbers = {1, 43, 87, 98, 9, 5};
      int max =numbers[0];
      for(int number : numbers){
          if(max < number){
              max = number;
          }
      }
        System.out.println("Maksimum deyer " + max);



            int[] reqemler = {10, 20, 30};
            //// defolt olaraq sum 0 dan gotururuk 0 + 10 +20+30=60
            int sum = 0;
            for (int cem : reqemler) {
                sum += cem;
            }
            System.out.println("Deyerlerin cemi " + sum);


        }

    }


