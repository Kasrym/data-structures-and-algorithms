/**
 * Class to store car objects to track arrival time, car ID, wait time, and price.
 * @author Nicholas Webb
 * @date 2024-04-07
 */
public class Car implements Comparable<Car>{
    private int arrivalTime;
    private int carID;
    private int wait;
    private double price;

    /**
     * Constructor to build a car object.
     * @param carID int for ID of car
     * @param arrivalTime int for arrival time of car.
     * @param price price car is paying for wash.
     */
    public Car(int carID, int arrivalTime, double price) {
        this.carID = carID;
        this.arrivalTime = arrivalTime;
        this.price = price;
    }

    /**
     * Setter method for car ID
     * @param carID int ID of car as it is parsed in from file.
     */
    public void setCarID(int carID) {
        this.carID = carID;
    }

    /**
     * Getter method for car ID
     * @return int car ID
     */
    public int getCarID() {
        return this.carID;
    }

    /**
     * Getter method for arrival time
     * @return int arrival time
     */
    public int getArrivalTime() {
        return this.arrivalTime;
    }

    /**
     * Getter method for price car is paying
     * @return double price
     */
    public double getPrice() {
        return this.price;
    }

    /**
     * Setter method to set cars wait time.
     * @param wait int wait time.
     */
    public void setWaitTime(int wait) {
        this.wait = wait;
    }

    /**
     * Getter method to return car's wait time.
     * @return int wait time
     */
    public int getWaitTime() {
        return this.wait;
    }

    /**
     * Overridden method to compare a car object to the one calling 
     * this method.
     * @param Car o Car object to be compared
     * @return int Ordering for comparing
     */
    @Override
    public int compareTo(Car o) {
        if (this.price > o.price) return 1;
        if (this.price < o.price) return -1;
        else return 0;
    }
}