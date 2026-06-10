/*
 * Solution Template for Shopping Spree
 *
 * Australian Informatics Olympiad 2024
 *
 * This file is provided to assist with reading of input and writing of output
 * for the problem. You may modify this file however you wish, or
 * you may choose not to use this file at all.
 */

import java.io.*;

class Solution {

    /* N is the number of items. */
    private static int N;

    /* K is the number of coupons. */
    private static int K;

    /* costs contains the costs of the items. */
    private static int costs[] = new int[200005];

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

        /* Read the value of N, K, and the costs. */
        N = Integer.parseInt(readToken(input_reader));
        K = Integer.parseInt(readToken(input_reader));
        for (int i = 0; i < N; i++) {
            costs[i] = Integer.parseInt(readToken(input_reader));
        }

        int distance = 0;

        for (; K > 0; K--) {
            answer += costs[distance];
            costs[distance] = 0;
            costs[N - distance - 1] = 0;

            distance++;
        }

        int newCosts[] = new int[N];

        int newLength = 0;
        for (int i = 0; i < costs.length; i++) {
            if (costs[i] != 0) {
                newCosts[newLength] = costs[i];
                newLength++;
            }
        }

        for (int count = 0; count < newLength; ) {
            answer += newCosts[newLength - count - 1];
            count += 2;
        }

        /* Write the answer. */
        output_writer.write(answer + "\n");

        /* Close the input_reader and output_writer. */
        input_reader.close();
        output_writer.close();
    }
}
