public class e7 {
    public static void main(String[] args) {
        String sr = new String("Ajay Devgn");
        StringBuffer sb = new StringBuffer(sr);

        sb.append("Shetty");
        System.out.println(sb);
        sb.insert(sb.indexOf("S"), " ");
        System.out.println(sb);
        sb.delete(sb.indexOf("D"), sb.indexOf("S"));
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
        System.out.println(sb.capacity());
    }
}
