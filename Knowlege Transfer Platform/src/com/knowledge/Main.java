package com.knowledge;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        KnowledgeDAO dao = new KnowledgeDAO();

        while (true) {
            System.out.println("\n===== KNOWLEDGE TRANSFER PLATFORM =====");
            System.out.println("1. Add Knowledge");
            System.out.println("2. View All Knowledge");
            System.out.println("3. Update Knowledge");
            System.out.println("4. Delete Knowledge");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    dao.addKnowledge(new Knowledge(title, desc, author));
                    break;

                case 2:
                    dao.viewAllKnowledge();
                    break;

                case 3:
                    System.out.print("Enter Title to Update: ");
                    String titleToUpdate = sc.nextLine();
                    System.out.print("Enter New Description: ");
                    String newDesc = sc.nextLine();
                    dao.updateKnowledge(titleToUpdate, newDesc);
                    break;

                case 4:
                    System.out.print("Enter Title to Delete: ");
                    String titleToDelete = sc.nextLine();
                    dao.deleteKnowledge(titleToDelete);
                    break;

                case 5:
                    System.out.println("👋 Exiting... Thank you!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("❌ Invalid Choice! Try again.");
            }
        }
    }
}
