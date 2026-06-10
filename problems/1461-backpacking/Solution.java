/*
 * Solution Template for Backpacking
 *
 * Australian Informatics Olympiad 2024
 *
 * This file is provided to assist with reading of input and writing of output
 * for the problem. You may modify this file however you wish, or
 * you may choose not to use this file at all.
 */

import java.io.*;

class Solution {

    /* N is the number of towns. */
    private static int N;

    /* K is the maximum number of cans that Norman can fit in his backpack. */
    private static int K;

    /*
     * D contains the distances between the towns. Note that the array starts
     * from 0, and so the values are D[0] to D[N-2].
     */
    private static int D[] = new int[200005];

    /*
     * C contains the cost of food in each town. Note that the array starts
     * from 0, and so the values are C[0] to C[N-1].
     */
    private static int C[] = new int[200005];

    private static int answer;

    /*
     * Read the next token from the input file.
     * Tokens are separated by whitespace, i.e., spaces, tabs and newlines.
     * If end-of-file is reached then an empty string is returned.
     */
    private static String readToken(BufferedReader in) throws IOException {
        StringBuffer ans = new StringBuffer();
        int next;

        /* Skip any initial whitespace. */
        next = in.read();
        while (next >= 0 && Character.isWhitespace((char) next))
            next = in.read();

        /* Read the following token. */
        while (next >= 0 && !Character.isWhitespace((char) next)) {
            ans.append((char) next);
            next = in.read();
        }

        return ans.toString();
    }

    public static void main(String[] args) throws IOException {
        /* Open the input and output streams for stdin and stdout. */
        BufferedReader input_reader = new BufferedReader(new InputStreamReader(
                System.in));
        BufferedWriter output_writer = new BufferedWriter(
                new OutputStreamWriter(System.out));

        /* Read the values of N, K, D, and C. */
        N = Integer.parseInt(readToken(input_reader));
        K = Integer.parseInt(readToken(input_reader));
        for (int i = 0; i < N - 1; i++) {
            D[i] = Integer.parseInt(readToken(input_reader));
        }
        for (int i = 0; i < N; i++) {
            C[i] = Integer.parseInt(readToken(input_reader));
        }

        /* 
        N: Amount of towns in total
        K: Maximum capacity of bread
        D[i]: The required amount of days to travel to the (i + 1)th town
        C[i]: The cost per bread at ith town
        */

        /*
        Example input:
        N: 4
        K: 5
        D[3] = 2 3 1
        C[4] = 3 4 2 1
        
        Expected output:
        11
        */

        int currentBread = 0;
        
        for (int currentTownIndex = 0; currentTownIndex < N; ) {
            
        }

        /* Write the answer. */
        output_writer.write(answer + "\n");

        /* Close the input_reader and output_writer. */
        input_reader.close();
        output_writer.close();
    }
}
