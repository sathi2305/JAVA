public class StringBufferExample {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Hello");
        sb.append(" World");
        sb.insert(6, "Java ");
        sb.reverse();
        sb.reverse();
        sb.replace(0, 5, "Hi");
        System.out.println(sb);
    }
}

