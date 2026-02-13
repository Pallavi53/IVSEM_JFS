public class SinkNodesCount {

    static int n = 5;

    // Static adjacency matrix
    static int[][] adjMatrix = {
        {0, 1, 1, 0,1},
        {0, 0, 0, 1, 0},
        {0, 0, 0, 1, 1},
        {0, 0, 0, 0, 0},
	{0, 0, 0, 0, 0},
    };

    // Function to count sink nodes
    static int countSinkNodes() {
        int sinkCount = 0;

        for (int i = 0; i < n; i++) {
            int outDegree = 0;
            int inDegree = 0;

            for (int j = 0; j < n; j++) {

                // Count outgoing edges
                if (adjMatrix[i][j] == 1) {
                    outDegree++;
                }

                // Count incoming edges
                if (adjMatrix[j][i] == 1) {
                    inDegree++;
                }
            }

            if (outDegree == 0 && inDegree > 0) {
                sinkCount++;
            }
        }

        return sinkCount;
    }

    public static void main(String[] args) {
        int result = countSinkNodes();
        System.out.println("Number of sink nodes: " + result);
    }
}
