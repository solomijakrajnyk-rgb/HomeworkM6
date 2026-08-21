package org.example;

public class App {

    public static void main(String[] args) {
        DatabaseQueryService queryService = new DatabaseQueryService();

        System.out.println("Longest project:");
        System.out.println(queryService.findLongestProject());

        System.out.println("\nClients with maximum number of projects:");
        System.out.println(queryService.findMaxProjectsClient());

        System.out.println("\nWorkers with maximum salary:");
        System.out.println(queryService.findMaxSalaryWorker());

        System.out.println("\nYoungest and oldest workers:");
        System.out.println(queryService.findYoungestEldestWorkers());

        System.out.println("\nProject prices:");
        System.out.println(queryService.printProjectPrices());
    }
}
