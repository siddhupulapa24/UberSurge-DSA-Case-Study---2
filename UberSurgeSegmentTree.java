public class UberSurgeSegmentTree {

    static int[] tree;
    static int[] lazy;
    static int n = 16;

    static void build(int node, int start, int end) {

        if (start == end) {
            tree[node] = 1; // initial surge = 1
            return;
        }

        int mid = (start + end) / 2;

        build(2 * node, start, mid);
        build(2 * node + 1, mid + 1, end);

        tree[node] = Math.max(tree[2 * node], tree[2 * node + 1]);
    }

    static void updateRange(int node, int start, int end,
                            int l, int r, int value) {

        if (lazy[node] != 0) {
            tree[node] += lazy[node];

            if (start != end) {
                lazy[2 * node] += lazy[node];
                lazy[2 * node + 1] += lazy[node];
            }

            lazy[node] = 0;
        }

        if (start > r || end < l)
            return;

        if (start >= l && end <= r) {

            tree[node] += value;

            if (start != end) {
                lazy[2 * node] += value;
                lazy[2 * node + 1] += value;
            }
            return;
        }

        int mid = (start + end) / 2;

        updateRange(2 * node, start, mid, l, r, value);
        updateRange(2 * node + 1, mid + 1, end, l, r, value);

        tree[node] = Math.max(tree[2 * node], tree[2 * node + 1]);
    }

    static int queryMax(int node, int start, int end,
                        int l, int r) {

        if (lazy[node] != 0) {

            tree[node] += lazy[node];

            if (start != end) {
                lazy[2 * node] += lazy[node];
                lazy[2 * node + 1] += lazy[node];
            }

            lazy[node] = 0;
        }

        if (start > r || end < l)
            return Integer.MIN_VALUE;

        if (start >= l && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        int left = queryMax(2 * node, start, mid, l, r);
        int right = queryMax(2 * node + 1, mid + 1, end, l, r);

        return Math.max(left, right);
    }

    public static void main(String[] args) {

        tree = new int[4 * n];
        lazy = new int[4 * n];

        build(1, 0, n - 1);

        // Uber surge updates

        updateRange(1, 0, n - 1, 3, 9, 5);   // +0.5
        updateRange(1, 0, n - 1, 7, 14, 3);  // +0.3

        System.out.println(
            "Max Surge [0,15] = "
            + queryMax(1, 0, n - 1, 0, 15)
        );

        updateRange(1, 0, n - 1, 2, 6, 7);   // +0.7

        System.out.println(
            "Max Surge [4,10] = "
            + queryMax(1, 0, n - 1, 4, 10)
        );
    }
}