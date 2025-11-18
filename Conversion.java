import java.util.Arrays; 
public class Conversion {

    public static void main(String[] args){
        //Creating arrays for the listed feet and meters, as well as setting up new arrays for the conversions to go into
        int[] Feet = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] Meters = {20, 25, 30 ,35, 40, 45, 50, 55, 60, 65};
        double[] MeteredFeet = new double[Feet.length];
        double[] FeetedMeter = new double[Meters.length];
            for (int i = 0; i < Feet.length; i++){
                MeteredFeet[i] = Feet[i] * 0.305;
            }
            for (int i = 0; i < Meters.length; i++){
                FeetedMeter[i] = Meters[i] * 3.279;
            }
    System.out.println("Feet: " + Arrays.toString(Feet) + " ");
    System.out.println("Feet to Meters: " + Arrays.toString(MeteredFeet) + " ");
    System.out.println("Meters: " + Arrays.toString(Meters) + " ");
    System.out.println("Meters to Feet: " + Arrays.toString(FeetedMeter) + " ");
   } 
}

//{20, 25, 30 ,35, 40, 45, 50, 55, 60, 65}
//{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}