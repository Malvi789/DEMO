package varaible;

import com.sun.jdi.request.InvalidRequestStateException;

public class DemoVariables {

    public static void main(String[] args) {
        //DATA TYPE
        //ABCD---->
        /*
         ABCD ----- String
         X--     Char
         1,2,3,4--- int
         2.3,.3.5, 0.6 -- double
         true/false    -- boolean

         Variable SYNTAX
         DATATYPE variableName;

        */

        String name; // I have declared one variable of String datatype
        // assign a data   varname=DATA;
        name = "RAJ";
        System.out.println("printng name --" + name);
        name = "MOHIT";
        System.out.println("printng name --" + name);

        char section = 'A';
        System.out.println("printing section " + section);
        int age = 21;
        System.out.println("prniting age" + age);
        double price = 23.67;
        System.out.println("price--" + price);

        // create 3 string type ,3 int, 3 decimal
        System.out.println("printing name --" + name);
        name = "KAVITA";
        System.out.println("printing name ---" + name);

        name = "VEER";
        System.out.println("printing name  --" + name);

        char section_B = 'B';
        System.out.println("printing section" + section);

        int age_b = 22;
        System.out.println("printing age" + age);

        double price_b = 27.34;
        System.out.println("price--" + price);

        char section_c = 'C';
        System.out.println("printing section" + section);

        int age_c = 27;
        System.out.println("printing age" + age);

        double price_c = 36.12;
        System.out.println("price--" + price);

        char section_d = 'D';
        System.out.println("printing section" + section);

        int age_d = 34;
        System.out.println("printing age" + age);

        double price_d = 29;
        System.out.println("price--" + price);

        char section_e = 'E';
    System.out.println("price--" +price);}}