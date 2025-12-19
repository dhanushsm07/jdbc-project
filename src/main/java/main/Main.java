package main;

import dao.ApplicantDAO;
import exception.ApplicationException;
import model.Applicant;
import util.ValidationUtil;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ApplicantDAO applicantDAO = new ApplicantDAO();

        while(true){
            System.out.println("\n1. Add Applicant");
            System.out.println("2. View All Applicants");
            System.out.println("3. Update Applicant");
            System.out.println("4. Delete Applicant");
            System.out.println("5. Exit");

            int choice = Integer.parseInt(sc.nextLine());


            try {
                switch (choice){
                    case 1 -> {
                        Applicant a = new Applicant();

                        System.out.print("Name: ");
                        a.setName(sc.nextLine());

                        System.out.print("Email: ");
                        a.setEmail(sc.nextLine());

                        System.out.print("Experience: ");
                        a.setBackground_experience(sc.nextLine());

                        System.out.print("Resume link/path: ");
                        a.setResume(sc.nextLine());

                        ValidationUtil.validate(a);
                        applicantDAO.addApllicant(a);
                    }

                    case 2 -> applicantDAO.getAllApplicants();

                    case 3 -> {
                        System.out.println("Enter the ID to update");
                        int id = Integer.parseInt(sc.nextLine());

                        Applicant existing = applicantDAO.getApplicantById(id);

                        if (existing == null) {
                            System.out.println("Applicant not found");
                            break;
                        }

                        Applicant ua = new Applicant();

                        System.out.print("New Name (" + existing.getName() + "): ");
                        String name = sc.nextLine();
                        ua.setName(name.isEmpty() ? existing.getName() : name);

                        System.out.print("New Email (" + existing.getEmail() + "): ");
                        String email = sc.nextLine();
                        ua.setEmail(email.isEmpty() ? existing.getEmail() : email);

                        System.out.print("New Experience (" + existing.getBackground_experience() + "): ");
                        String exp = sc.nextLine();
                        ua.setBackground_experience(exp.isEmpty() ? existing.getBackground_experience() : exp);

                        System.out.print("New Resume (" + existing.getResume() + "): ");
                        String resume = sc.nextLine();
                        ua.setResume(resume.isEmpty() ? existing.getResume() : resume);

                        ValidationUtil .validate(ua);

                        boolean updated = applicantDAO.updateApplicant(id, ua);

                        System.out.println(
                                applicantDAO.updateApplicant(id, ua)
                                        ? "Updated successfully"
                                        : "ID not found"
                        );
                    }

                    case 4 -> {
                        System.out.println("Enter ID to delete");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.println(
                                applicantDAO.deleteApplicant(id)
                                        ? "Deleted Successfully"
                                        : "ID not found"
                                );
                    }

                    case 5 -> System.exit(0);

                    default -> System.out.println("Invalid Choice");
                }
            } catch (ApplicationException e) {
                System.out.println("Applicant Validation Error" + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Database Error" + e.getMessage());
            }
        }
    }
}