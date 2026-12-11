class A{
    void show(){
        System.out.println("Method from class A");
    }
}
class B extends A{

}
class C extends A{

}

//class D extends B, C{
//    //compilation error
//}

/*if B and C extends show() method from A,
and D wants to access show() from B or C then
the compiler cannot determine which show() should it use
This is diamond problem.
* */


public class diamondProblem {
}
