import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdDraw;
import edu.princeton.cs.algs4.StdOut;

public class BruteCollinearPoints {

    private final LineSegment[] segments;
    private int segmentCount;

    public BruteCollinearPoints(Point[] points) {
        if (points == null) throw new IllegalArgumentException();
        int n = points.length;
        for (int i = 0; i < n; i++) if (points[i] == null) throw new IllegalArgumentException();

        segments = new LineSegment[n * n];
        segmentCount = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                for (int k = j + 1; k < n; k++) {
                    for (int m = k + 1; m < n; m++) {
                        if (isCollinear(points[i], points[j], points[k], points[m])) {
                            Point[] four = {points[i], points[j], points[k], points[m]};
                            java.util.Arrays.sort(four);
                            segments[segmentCount++] = new LineSegment(four[0], four[3]);
                        }
                    }
                }
            }
        }
    }

    private boolean isCollinear(Point p, Point q, Point r, Point s) {
        return p.slopeTo(q) == p.slopeTo(r) && p.slopeTo(q) == p.slopeTo(s);
    }

    public int numberOfSegments() {
        return segmentCount;
    }

    public LineSegment[] segments() {
        LineSegment[] copy = new LineSegment[segmentCount];
        System.arraycopy(segments, 0, copy, 0, segmentCount);
        return copy;
    }
}