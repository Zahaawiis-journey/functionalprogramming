package org.example;

public class ZeroOneTwoArgument {

    interface ZeroArgument {
        void myFunc();
    }

    public static void printZero(ZeroArgument z0) {
        z0.myFunc();
    }

    static void one(OneArgument test) {
        test.myFunc("heyy");
    }

    interface OneArgument {
        public void myFunc(String str);
    }
}
