
// 680610735 กสิภาคย์ นวลแปง

public class HealthRecord {

    // Stores the height of an individual in centimeters
    private int height;

    // Defines the minimum permitted height
    private static final int MIN_PERMITTED_HEIGHT = 30;

    // Defines the maximum permitted height
    private static final int MAX_PERMITTED_HEIGHT = 275;

    // Defines the default height when the input is invalid
    private static final int DEFAULT_HEIGHT = 165;

    // Stores the tallest height recorded in all objects
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;

    // Stores the shortest height recorded in all objects
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;

    // Counts the number of HealthRecord objects
    private static int counter = 0;

    // Stores the average height of all objects
    private static double averageHeight = 0.0;

    // Checks whether this object has already been included in the average
    private boolean countedInAverage = false;

    // Constructor initializes the height using setHeight()
    public HealthRecord(int height) {
        this.setHeight(height);

        // Increments the number of objects
        counter++;

        // Marks this object as included in the average
        countedInAverage = true;
    }

    // Returns the current height
    public int getHeight() {
        return height;
    }

    // Sets the height and validates the input value
    public void setHeight(int height) {

        // Stores the previous height
        int oldHeight = this.height;

        // Checks whether the height is within the permitted range
        if (height >= MIN_PERMITTED_HEIGHT &&
                height <= MAX_PERMITTED_HEIGHT) {

            this.height = height;

        } else {

            // Assigns the default height if the input is invalid
            this.height = DEFAULT_HEIGHT;
        }

        // Updates the average height
        if (countedInAverage) {

            // Updates the existing object's contribution
            averageHeight += (double) (this.height - oldHeight) / counter;

        } else {

            // Adds a new object to the average calculation
            averageHeight = (averageHeight * counter + this.height)
                    / (counter + 1);
        }

        // Updates the tallest height if the current height is greater
        if (this.height > tallestHeight) {
            tallestHeight = this.height;
        }

        // Updates the shortest height if the current height is smaller
        if (this.height < shortestHeight) {
            shortestHeight = this.height;
        }
    }

    // Returns the tallest height recorded
    public static int getTallestHeight() {
        return tallestHeight;
    }

    // Returns the shortest height recorded
    public static int getShortestHeight() {
        return shortestHeight;
    }

    // Returns the average height
    public static double getAverageHeight() {
        return averageHeight;
    }

    // Returns the height details of this individual
    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    // Returns the overall height statistics of the class
    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight() + "\n" +
                "The average height (cm): " +
                String.format("%.2f", getAverageHeight());
    }

    // Displays the overall height statistics of the class
    public static void displayClassDetails() {
        System.out.println(getClassDetails());
    }
}
