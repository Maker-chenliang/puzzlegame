package UI;

import java.util.Random;

public class CodeUtil {
    private CodeUtil() {

    }
    static String Code="ABCDEFGHIJKLMNOPQRSTUVWXYZabcdeghijklmnopqrstuvwxyz0123456789";
    public static String getCode()
    {
        int codeLgenth=4;
        Random u=new Random();
        StringBuilder captcha=new StringBuilder();
        for(int i=0;i<codeLgenth;i++)
        {
            int randomIndex=u.nextInt(Code.length());
            captcha.append(Code.charAt(randomIndex));
        }
        return captcha.toString();
    }
}
