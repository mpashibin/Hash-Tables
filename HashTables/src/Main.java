import java.util.Random;

public class Main {

    public static void main(String[] args) {
        HashTableSC<String, Integer> hTable = new HashTableSC<>();

        Random rando = new Random();
        int intKey = 0;
        String removeKey = "";

        for(int i = 0; i < 15; i++) {
            StringBuilder keySB = new StringBuilder();

            for(int k = 0; k < 5; k++) {
                intKey = rando.nextInt(65, 91);
                keySB.append((char)intKey);
            }

            int value = (int)(Math.random() * 100);
            String key = keySB.toString();

            hTable.put(key, value);

            if(i == 8) {
                removeKey = key;
            }
        }

        System.out.println(hTable);

        System.out.println("Table size: " + hTable.size());
        System.out.println("Removed - " + hTable.remove(removeKey));
        System.out.println("Table size: " + hTable.size());
        System.out.println("");
        System.out.println("Remove Key: " + removeKey);
        System.out.println(hTable);


        System.out.println("Hash of Josh: " + hashMultiplication("Josh"));
        System.out.println("Hash of Thomas: " + hashMidSquare("Thomas"));
    }

    public static int hashMultiplication(String key) {
        int tableSize = 40;
        double A = 0.25436;
        int k = key.hashCode();

        double moduloEquation = (k * A) % 1;
        int hashValue = (int) Math.floor(tableSize * moduloEquation);

        return Math.abs(hashValue);
    }

    public static int hashMidSquare(String key) {
        int tableSize = 100;
        int k = key.hashCode();
        int keySquared = k * k;

        // Find how many digits we need to take from the middle based on table size
        int hashSize = (int) Math.log10(tableSize);

        // Find how many digits are in the squared value
        String squaredString = Long.toString(keySquared);
        int digitNumber = squaredString.length();

        // Find the middle digits
        int middleIndex = digitNumber / 2;
        int startIndex = middleIndex - (hashSize / 2);
        int middleDigits = 0;

        // Take out the middle digits
        for (int i = 0; i < hashSize; i++) {
            char currentDigitChar = squaredString.charAt(startIndex + i);
            int currentDigit = Character.getNumericValue(currentDigitChar);
            middleDigits = middleDigits * 10 + currentDigit;
        }

        int hashValue = middleDigits % tableSize;
        
        return Math.abs(hashValue);
    }
}
