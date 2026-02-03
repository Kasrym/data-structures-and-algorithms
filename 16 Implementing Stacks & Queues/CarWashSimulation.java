import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

/**
 * Class for CarWashSimulation. This class also contains the main method.
 * It reads the data from an outside file called carwash.txt. No user input needed.
 * Uses a queue to process the outside queue, and a priority queue to process the order 
 * for wash. When queues are empty prints stats.
 * @author Nicholas Webb
 * @version 2024-04-07
 */
public class CarWashSimulation {

    /**
     * parseData method. Builds a queue from the file read in and creates each
     * car object.
     * @return Queue<Car>
     */
    public static Queue<Car> parseData(){
        Scanner input = null;
        Queue<Car> outsideQueue = new Queue<>();
        try {
            input = new Scanner(new FileReader("carwash.txt"));
            int count = 1;
            while (input.hasNextLine()) {
                String line = input.nextLine();
                String[] newCar = line.split("\s");
                outsideQueue.enqueue(new Car(count, Integer.parseInt(newCar[0]), Double.parseDouble(newCar[1])));
                count++;
            }
        } catch (IOException e) {
            System.err.println("Error with parsing file. Check it is in the same directory");
        } finally {
            if (input != null) input.close();
        }
        return outsideQueue;
    }

    /**
     * PrintQueue Method to print the current queue. It is here because
     * PriorityQueue is generic and methods from Car need to be accessed.
     * @param queue MyPriorityQueue<Car> pased in.
     */
    public static void printQueue(MyPriorityQueue<Car> queue) {
        MyPriorityQueue.Node<Car> current = queue.head;
        System.out.print("[");
        while (current != null) {
            System.out.print(current.data.getCarID() + " ");
            current = current.next;
        }
        System.out.print("]\n");
    }

    /**
     * Main method for Car Wash Simulation. It contains all the logic to call
     * reading the file, and processing of the queues from the outside to the 
     * wait priority queue and controlling the wash itself. Once completed prints 
     * results.
     * @param args not used.
     */
    public static void main(String[] args) {
        Car washingNow = null;
        Car carMinWait = null;
        Car carMaxWait = null;
        Queue<Car> outsideQueue = parseData();
        MyPriorityQueue<Car> waitQueue = new MyPriorityQueue<>();
        int clock = 0;
        int maxWait = Integer.MIN_VALUE;
        int minWait = Integer.MAX_VALUE;
        int totalWait = 0;
        double totalSales = 0;
        int washedCars = 0;
        int washingTime = 0;
    
        while (!outsideQueue.isEmpty() || !waitQueue.isEmpty() || washingNow != null) {
            while (!outsideQueue.isEmpty() && outsideQueue.peek().getArrivalTime() == clock) {
                Car currentCar = outsideQueue.dequeue();
                waitQueue.insert(currentCar);
                System.out.printf(String.format("%d: Car %d ($%.2f) enters system\n", clock, currentCar.getCarID(), currentCar.getPrice()));
            }
    
            System.out.printf("%d: Waiting: ", clock);
            printQueue(waitQueue);
    
            if (washingNow != null && washingTime == 3) {
                System.out.print(String.format("%d: Car %d exits wash\n", clock, washingNow.getCarID()));
                washingNow = null;
                washedCars++;
                washingTime = 0;
            }
    
            if (!waitQueue.isEmpty() && washingNow == null) {
                Car nextCar = waitQueue.remove();
                nextCar.setWaitTime(Math.max(0, clock - nextCar.getArrivalTime()));
                if (nextCar.getWaitTime() < minWait) {
                    minWait = nextCar.getWaitTime();
                    carMinWait = nextCar;
                }
                if (nextCar.getWaitTime() > maxWait) {
                    maxWait = nextCar.getWaitTime();
                    carMaxWait = nextCar;
                }
                totalWait += nextCar.getWaitTime();
                totalSales += nextCar.getPrice();
                System.out.printf("%d: Car %d starts wash [Wait %d]\n", clock, nextCar.getCarID(), nextCar.getWaitTime());
                washingNow = nextCar;
            }
            clock++;
            washingTime++;
        }
    
        double averageWait = washedCars > 0 ? (double) totalWait / washedCars : 0;
        double averagePrice = washedCars > 0 ? totalSales / washedCars : 0;
    
        System.out.println("===============================================");
        System.out.printf("Cars Washed: %d\n", washedCars);
        System.out.printf("Min wait of %d [$%.2f] is %d\n", carMinWait.getCarID(), carMinWait.getPrice(), carMinWait.getWaitTime());
        System.out.printf("Max wait of %d [$%.2f] is %d\n", carMaxWait.getCarID(), carMaxWait.getPrice(), carMaxWait.getWaitTime());
        System.out.printf("Average wait is %.2f\n", averageWait);
        System.out.printf("Total sales is $%.2f\n", totalSales);
        System.out.printf("Average price is $%.2f\n", averagePrice);
    }    
}
