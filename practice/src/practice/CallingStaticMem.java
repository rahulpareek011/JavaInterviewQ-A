package practice;

// Static import allows using static members (like sqrt()) without qualifying them with class name.
import static java.lang.Math.*;

import java.lang.reflect.Method;

// ------------------------------------
// Static Method inside an Interface (since Java 8)
// ------------------------------------
interface MyInterface {
    static void staticMethod() {
        System.out.println("This is a static method in an interface.");
    }
}

// ------------------------------------
// Parent class with a static method
// ------------------------------------
class A {
    static void hello() {
        System.out.println("I'm show method");
    }
}

// ------------------------------------
// Main class demonstrating different ways
// to call static members in Java
// ------------------------------------
public class CallingStaticMem extends A {
    
    // static variable — shared among all instances
    static int num = 10;

    // static method
    static void show() {
        System.out.println(num);
    }

    public static void main(String[] args) throws Exception {

        // 1️. Using Class Name — ✅ Recommended way
        // Syntax: ClassName.staticMethod();
        CallingStaticMem.show();

        // 2️. Direct call — works because we are inside the same class
        // Compiler automatically treats it as CallingStaticMem.show();
        show();

        // 3️. Using Object Reference — ⚠️ Not recommended
        // Technically valid, but compiler gives a warning:
        // "static method should be accessed in a static way"
        CallingStaticMem c1 = new CallingStaticMem();
        c1.show();

        // 4️. Calling static method of Parent Class through Child Class
        // Since static methods are inherited, they can be called via subclass.
        CallingStaticMem.hello();

        // 5️. Using static import
        // We imported all static members of java.lang.Math
        // So we can use sqrt() directly without Math.sqrt()
        System.out.println(sqrt(25));

        // 6️. Using Reflection — dynamically invoking static method (advanced)
        // Uncomment to see in action:
        // Method m = CallingStaticMem.class.getMethod("show");
        // m.invoke(null); // Pass null because static methods don't need an object

        // 7️. Calling static method from an Interface
        // Since Java 8, interfaces can have static methods.
        // Must be called using the interface name.
        MyInterface.staticMethod();
    }
}
