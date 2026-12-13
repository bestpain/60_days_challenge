
class TreeNode {
    public int value;
    public TreeNode left;
    public TreeNode right;

    public TreeNode(int value) {
        this.value = value;
    }

    public TreeNode(int value, TreeNode left, TreeNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }

    public void setLeft(TreeNode left) {
        this.left = left;
    }

    public void setRight(TreeNode right) {
        this.right = right;
    }
}


public class TreeTraversal {
    public static void main(String[] args) {
        TreeNode a = new TreeNode(3);
        TreeNode b = new TreeNode(7);
        TreeNode c = new TreeNode(20);
        TreeNode g = new TreeNode(12);
        TreeNode d = new TreeNode(5, a, b);
        TreeNode e = new TreeNode(15, g, c);
        TreeNode f = new TreeNode(10, d, e);

        postorderTraversal(f);
        System.out.println(maximumDepth(f));
        System.out.println(search(f, 12));

    }

    // 10 5 3 7 15 20
    public static void preorderTraversal(TreeNode root) {
        if (root == null) return;

        System.out.println(root.value);
        preorderTraversal(root.left);
        preorderTraversal(root.right);

    }

    // 3 5 7 10 15 20
    public static void inorderTraversal(TreeNode root) {
        if (root == null) return;
        inorderTraversal(root.left);
        System.out.println(root.value);
        inorderTraversal(root.right);
    }

    // 3 7 5 20 15 10
    public static void postorderTraversal(TreeNode root) {
        if (root == null) return;
        postorderTraversal(root.left);
        postorderTraversal(root.right);
        System.out.println(root.value);

    }

    public static int maximumDepth(TreeNode root) {
        if (root == null) return 0;

        return 1 + Math.max(maximumDepth(root.left), maximumDepth(root.right));
    }

    public static boolean search(TreeNode root, int target ){
        if(root == null) return false;
        if(root.value == target) return true;

        return search(root.left, target) || search(root.right, target);
    }
}
