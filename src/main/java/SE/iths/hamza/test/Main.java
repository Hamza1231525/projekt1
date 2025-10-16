package SE.iths.hamza.test;
//Betyder att min kod ligger i ett paket som heter projektuppgift.
// Ett paket är som en mapp som håller ordning på mina klasser.



public class Main {
    // Klassen heter Main, och det är här mitt program ligger.


    public static void main(String[] args) {
        // är huvud metoden där programmet startar .
        // Här skapas en array med tre ord: "Hello", "World" och "!".

        String[] ordArray = {"Hello", "World", "!"};



        // Sedan anropar metoden skrivUtArray
        // och skickar med arrayen som parameter.

        skrivUtArray(ordArray);
    }


    // Metoden skrivUtArray loppar igenom och skrivet ut hello, world och !
    public static void skrivUtArray(String[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }
}





// Det visar att jag kan använda paket, klasser, metoder och arrayer i Java.

