package task1;

public class Main {
    public static void main(String[] args){
        NumberStack s = new NumberStack();
        s.push(1);
        s.push(2);
        s.push(3);

        s.set(0, 99);

        IO.println(s.pop()); //3
        IO.println(s.pop()); //2
        IO.println(s.pop()); //

    }
}
