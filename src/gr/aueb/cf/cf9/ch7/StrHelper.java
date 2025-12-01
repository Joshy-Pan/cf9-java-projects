package gr.aueb.cf.cf9.ch7;

public class StrHelper {

    public static void main(String[] args) {

        String str1 = "Athens";
        String str2 = "athens";
        String str3 = "Athens";
        String str4 = new String("Athens");
        String str5 = "Athens";

        boolean equals1 = str1 == str2;
        boolean equals2 = str1 == str4;
        boolean equals3 = str1 == str5;

    }
}
