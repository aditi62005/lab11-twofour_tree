import java.util.ArrayList;
import java.util.List;

class TwoFourNode {
    List<Integer> keys;
    List<TwoFourNode> kids;
    TwoFourNode par;

    TwoFourNode() {
        keys = new ArrayList<>();
        kids = new ArrayList<>();
        par = null;
    }

    boolean isLeaf() {
        return kids.isEmpty();
    }

    boolean isFull() {
        return keys.size() == 3;
    }

    TwoFourNode getNextChild(int k) {
        int i = 0;
        while (i < keys.size() && k > keys.get(i)) {
            i++;
        }
        return kids.get(i);
    }

    void insertKey(int k) {
        int i = 0;
        while (i < keys.size() && k > keys.get(i)) {
            i++;
        }
        keys.add(i, k);
    }
}

public class TwoFourTree {

    private TwoFourNode root;

    public TwoFourTree() {
        root = new TwoFourNode();
    }

    public void insert(int k) {
        TwoFourNode n = root;
        while (!n.isLeaf()) {
            n = n.getNextChild(k);
        }
        n.insertKey(k);
        while (n != null && n.keys.size() > 3) {
            split(n);
            n = n.par;
        }
    }

    private void split(TwoFourNode n) {
        List<Integer> ks = new ArrayList<>(n.keys);
        List<TwoFourNode> cs = new ArrayList<>(n.kids);

        int midIdx = 1;
        int midKey = ks.get(midIdx);

        TwoFourNode left = n;
        TwoFourNode right = new TwoFourNode();

        left.keys.clear();
        left.keys.add(ks.get(0));

        right.keys.clear();
        for (int i = midIdx + 1; i < ks.size(); i++) {
            right.keys.add(ks.get(i));
        }

        left.kids.clear();
        right.kids.clear();
        if (!cs.isEmpty()) {
            for (int i = 0; i <= midIdx; i++) {
                TwoFourNode c = cs.get(i);
                left.kids.add(c);
                c.par = left;
            }
            for (int i = midIdx + 1; i < cs.size(); i++) {
                TwoFourNode c = cs.get(i);
                right.kids.add(c);
                c.par = right;
            }
        }

        if (n.par == null) {
            TwoFourNode newRoot = new TwoFourNode();
            newRoot.keys.add(midKey);
            newRoot.kids.add(left);
            newRoot.kids.add(right);
            left.par = newRoot;
            right.par = newRoot;
            root = newRoot;
        } else {
            TwoFourNode p = n.par;
            int idx = p.kids.indexOf(n);
            p.kids.set(idx, left);
            left.par = p;

            p.keys.add(idx, midKey);
            p.kids.add(idx + 1, right);
            right.par = p;
        }
    }

    public void inorder() {
        System.out.print("Inorder: ");
        inorder(root);
        System.out.println();
    }

    private void inorder(TwoFourNode n) {
        if (n == null) return;
        if (n.isLeaf()) {
            for (int k : n.keys) {
                System.out.print(k + " ");
            }
        } else {
            int i;
            for (i = 0; i < n.keys.size(); i++) {
                inorder(n.kids.get(i));
                System.out.print(n.keys.get(i) + " ");
            }
            if (i < n.kids.size()) {
                inorder(n.kids.get(i));
            }
        }
    }
}
