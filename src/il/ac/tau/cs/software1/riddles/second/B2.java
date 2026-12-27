package il.ac.tau.cs.software1.riddles.second;

public class B2 {
	
    public A2 getA(int num){
        return new AWithNum(num);
    }

    public class AWithNum extends A2{

        private int num;

        public AWithNum(int num){
            this.num = num;
        }

        @Override
        public String foo(String str) {
            int lengOfInput = str.length() / (this.num + 1);
            return str.substring(0, lengOfInput);
    }
    }
}
