package oops.com;

public class UC6 {
public UC6() {
}

public static String[] getOPattern() {
   return new String[]{" ***** ", "*     *", "*     *", "*     *", "*     *", "*     *", " ***** "};
}

public static String[] getPPattern() {
   return new String[]{" ****** ", "*      *", "*      *", " ****** ", "*       ", "*       ", "*       "};
}

public static String[] getSPattern() {
   return new String[]{" ***** ", "*      ", "*      ", " ***** ", "      *", "      *", " ***** "};
}

public static void main(String[] var0) {
   String[] var1 = getOPattern();
   String[] var2 = getOPattern();
   String[] var3 = getPPattern();
   String[] var4 = getSPattern();

   for(int var5 = 0; var5 < var1.length; ++var5) {
      System.out.println(var1[var5] + "   " + var2[var5] + "   " + var3[var5] + "   " + var4[var5]);
   }

}
}