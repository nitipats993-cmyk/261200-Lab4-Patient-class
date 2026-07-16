public class HealthRecord {
    // Instance field
    private int height;// person's height in centimeters
    // Lab 4.2 Enhanced the health
    private static int counter = 0;      // count number of objects
    private static double averageHeight; // track average height

    // Constants (static final)
    private static final int MIN_PERMITTED_HEIGHT = 30; // The shortest height that can input in the system
    private static final int MAX_PERMITTED_HEIGHT = 275; // The highest height that can input in the system
    private static final int DEFAULT_HEIGHT = 165; // When the input height is out of the range, it will be indicated as default

    // TODO: Initialize appropriately
    // Class-level tracking (static)
    private static int tallestHeight = MIN_PERMITTED_HEIGHT;
    private static int shortestHeight = MAX_PERMITTED_HEIGHT;

    public HealthRecord(int height) {
        this.setHeight(height); // settle the max, min and default permitted height
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int height) {
        // TODO: Validate height is within permitted range
        if (height > MIN_PERMITTED_HEIGHT && height < MAX_PERMITTED_HEIGHT) {
            this.height = height;
            // TODO: Update tallest and shortest heights
            if (this.height > tallestHeight) {
                tallestHeight = this.height;
            }
            if (this.height < shortestHeight) {
                shortestHeight = this.height;
            }

            averageHeight = (averageHeight*counter + height)/(counter + 1);
            counter++;
            // Update average using: y' = (y*n + x)/(n+1)
            // Where:
            // y' = new average
            // y = current average
            // n = current count
            // x = new height value

        } else {
            this.height = DEFAULT_HEIGHT;
        }
    }
    public static double getAverageHeight(){
        return averageHeight;
    }

    public static int getTallestHeight() {
        return tallestHeight;
    }

    public static int getShortestHeight(){
        return shortestHeight;
    }

    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    public static String getClassDetails() {
        return "The tallest height (cm): " + getTallestHeight() + "\n" +
                "The shortest height (cm): " + getShortestHeight()+ "\n" +
                "The height average (cm):" + getAverageHeight();
    }
}