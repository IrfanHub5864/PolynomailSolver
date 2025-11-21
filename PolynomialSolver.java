import java.io.*;
import java.math.BigInteger;
import java.util.*;

public class PolynomialSolver {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder json = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) json.append(line.trim());
        String s = json.toString();

        int n = getIntValue(s, "\"n\"");
        int k = getIntValue(s, "\"k\"");

        List<BigInteger> roots = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            String key = "\"" + i + "\"";
            int objStart = s.indexOf(key);
            if (objStart == -1) continue;
            int blockStart = s.indexOf("{", objStart);
            int blockEnd = s.indexOf("}", blockStart);

            String block = s.substring(blockStart, blockEnd);
            String base = getStringValue(block, "\"base\"");
            String value = getStringValue(block, "\"value\"");

            BigInteger root = new BigInteger(value, Integer.parseInt(base));
            roots.add(root);
        }

        List<BigInteger> selected = roots.subList(0, k);

        List<BigInteger> coeff = new ArrayList<>();
        coeff.add(BigInteger.ONE);

        for (BigInteger r : selected) {
            List<BigInteger> newPoly = new ArrayList<>();
            newPoly.add(BigInteger.ZERO);
            for (int i = 0; i < coeff.size(); i++)
                newPoly.add(BigInteger.ZERO);

            for (int i = 0; i < coeff.size(); i++) {
                newPoly.set(i + 1, newPoly.get(i + 1).add(coeff.get(i)));
                newPoly.set(i, newPoly.get(i).subtract(coeff.get(i).multiply(r)));
            }
            coeff = newPoly;
        }

        System.out.println("Polynomial Coefficients (constant to highest degree):");
        for (int i = 0; i < coeff.size(); i++)
            System.out.println("a" + i + " = " + coeff.get(i));
    }

    private static int getIntValue(String s, String key) {
        int idx = s.indexOf(key);
        int colon = s.indexOf(":", idx);
        int comma = s.indexOf(",", colon);
        return Integer.parseInt(s.substring(colon + 1, comma).replaceAll("[^0-9]", ""));
    }

    private static String getStringValue(String s, String key) {
        int idx = s.indexOf(key);
        int colon = s.indexOf(":", idx);
        int start = s.indexOf("\"", colon + 1) + 1;
        int end = s.indexOf("\"", start);
        return s.substring(start, end);
    }
}
