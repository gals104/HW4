package il.ac.tau.cs.software1.riddles.first;

public class B1 extends A1{
    @Override
    public String foo() {
        C1 uselessC = new C1();
        String s = uselessC.foo();
        return s.substring(0, s.length() - 1);
    }
	 
}
