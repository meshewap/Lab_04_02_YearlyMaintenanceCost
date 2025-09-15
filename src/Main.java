public class Main {
        public static void main(String[] args) {
            // Hard-coded seasonal maintenance costs
            double springCost = 150.75;
            double summerCost = 200.50;
            double fallCost = 125.00;
            double winterCost = 250.25;

            // Calculate total yearly cost
            double totalCost = springCost + summerCost + fallCost + winterCost;

            // Display results
            System.out.println("Spring maintenance cost: $" + springCost);
            System.out.println("Summer maintenance cost: $" + summerCost);
            System.out.println("Fall maintenance cost: $" + fallCost);
            System.out.println("Winter maintenance cost: $" + winterCost);
            System.out.println("The total yearly maintenance cost is: $" + totalCost);
        }
}

