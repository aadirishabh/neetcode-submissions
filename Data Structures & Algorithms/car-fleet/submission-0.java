class Solution {
    public static int carFleet(int target, int[] position, int[] speed) {

        int n = position.length;
        int[][] cars = new int[n][2];

        //new to add position and speed together, and sort them
        for (int i = 0; i < n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }

        Arrays.sort(cars, (a, b) -> b[0] - a[0]);

        //find time now
        Deque<Double> timeMax = new ArrayDeque<>();
        for (int[] car : cars) {
            double time = (double) (target - car[0]) / car[1];
            if (timeMax.isEmpty() || time > timeMax.peek()) {
                timeMax.push(time);
            }
        }

        return timeMax.size();

    }
}
