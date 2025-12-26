import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdDraw;
import edu.princeton.cs.algs4.StdOut;

import java.util.Arrays;

public class FastCollinearPoints {

    private final LineSegment[] segments;
    private int count;

    public FastCollinearPoints(Point[] points) {
        if (points == null) throw new IllegalArgumentException();
        int n = points.length;
        Point[] copy = Arrays.copyOf(points, n);
        for (Point p : copy) if (p == null) throw new IllegalArgumentException();

        segments = new LineSegment[n * n];
        count = 0;

        Arrays.sort(copy);

        for (int i = 0; i < n; i++) {
            Point origin = copy[i];
            Point[] bySlope = Arrays.copyOf(copy, n);
            Arrays.sort(bySlope, origin.slopeOrder());

            for (int j = 1; j < n; ) {
                int k = j;
                while (k < n && origin.slopeTo(bySlope[j]) == origin.slopeTo(bySlope[k])) k++;

                if (k - j >= 3 && origin.compareTo(bySlope[j]) < 0) {
                    segments[count++] = new LineSegment(origin, bySlope[k - 1]);
                }
                j = k;
            }
        }
    }

    public int numberOfSegments() {
        return count;
    }

    public LineSegment[] segments() {
        return Arrays.copyOf(segments, count);
    }
}