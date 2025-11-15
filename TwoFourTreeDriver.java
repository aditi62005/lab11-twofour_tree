public class TwoFourTreeDriver {
    public static void main(String[] args) {
        TwoFourTree t = new TwoFourTree();

        int[] a = {10, 20, 30, 40, 50, 60, 70, 80, 90, 5, 15, 25, 35};
        for (int k : a) {
            t.insert(k);
        }

        t.inorder();
        System.out.println("Expected: 5 10 15 20 25 30 35 40 50 60 70 80 90");
    }
}
