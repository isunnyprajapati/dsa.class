import static java.lang.Math.*;

public class LineAlgorithms {
    public static void main(String[] args) {
        int x1 = 200, y1 = 180, x2 = 180, y2 = 160;
//        DDALine(x1, y1, x2, y2);
//        System.out.println();
//        DDAlineTest(x1, y1, x2, y2);
//        BresenhamLine(x1, y1, x2, y2);
        naiveLine(x1, y1, x2, y2);
    }

    // DDA Line revision
    static void DDAlineTest(int x1, int y1, int x2, int y2) {
        int dx = x2 - x1;
        int dy = y2 - y1;
        int steps = max(abs(dx), abs(dy));
        float x_inc = (float) dx / steps;
        float y_inc = (float) dy / steps;
        float x = x1, y = y1;
        for (int i = 0; i < steps; i++) {
            System.out.println("(" + round(x) + ", " + round(y) + ")");
            x += x_inc; y += y_inc;
        }
        System.out.println();
    }

    // Bresenham's Algorithm
    static void BresenhamLine(int x1, int y1, int x2, int y2) {
        int dx = x2 - x1;
        int dy = y2 - y1;
        int d = 2 * dy - dx;
        int steps = max(abs(dx), abs(dy));
        int x = x1, y = y1;
        for (int i = 0; i < steps; i++) {
            if (d < 0) {
                System.out.println((x + 1) + ", " + y);
                d = d + 2 * dy;
                x += 1; y += 1;
            }
            else {
                System.out.println((x + 1) + ", " + (y + 1));
                d = d + 2 * (dy - dx);
                x += 1;
            }
        }
    }

    // DDA Algorithm
    static void DDALine(int x1, int y1, int x2, int y2) {
        int dx = x2 - x1; int dy = y2 - y1;
        int step;
        step = Math.max(abs(dx), abs(dy));
        float x_inc = (float) dx / step;
        float y_inc = (float) dy / step;
        float x = x1; float y = y1;
        for (int i = 0; i < step; i++) {
            System.out.println("(" + round(x) + ", " + round(y) + ")");
            x += x_inc; y += y_inc;
        }
    }

    static void naiveLine(int x1, int y1, int x2, int y2) {
        float m = (float) (y2 - y1) / (float) (x2 - x1);
        float c = y1 - m * x1;
        for (int x = x1; x <= x2; x++) {
            float y = (m * x + c);
            int yl = Math.round(y);
            System.out.println(x + ", " + yl);
        }
    }

    // Helper function to "draw" or print a point
    private static void printPoint(int x, int y) {
        System.out.println("(" + x + ", " + y + ")");
    }
}
