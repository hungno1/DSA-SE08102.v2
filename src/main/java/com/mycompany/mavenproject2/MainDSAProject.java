/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

/**
 *
 * @author Admin
 */

// MainDSAProject.java
import java.util.Scanner;
import java.util.Random;
import java.util.InputMismatchException;

public class MainDSAProject {

    static Student randomStudent(int idx) {
        Random r = new Random();
        String id = "S" + (100 + idx);
        String name = "Student" + idx;
        double marks = Math.round((r.nextDouble() * 10.0) * 100.0) / 100.0;
        return new Student(id, name, marks);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentList studentList = new StudentList(50);

        // 10 sinh viên ngẫu nhiên
        for (int i = 0; i < 10; i++) studentList.add(randomStudent(i));

        System.out.println("=== Danh sách sinh viên ban đầu ===");
        studentList.displayAll();

        int choice = -1;
        do {
            System.out.println("\n===== MENU QUẢN LÝ SINH VIÊN =====");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Tìm kiếm sinh viên");
            System.out.println("5. Sắp xếp sinh viên");
            System.out.println("6. Hiển thị toàn bộ danh sách");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            try { // Xử lý lỗi nhập menu
                choice = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Vui lòng nhập số hợp lệ!");
                sc.nextLine(); // Clear buffer
                continue;
            }

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Nhập ID: ");
                    String id = sc.nextLine();
                    System.out.print("Nhập tên: ");
                    String name = sc.nextLine();

                    double marks = -1;
                    while (true) { // Xử lý lỗi nhập điểm
                        System.out.print("Nhập điểm: ");
                        try {
                            marks = sc.nextDouble();
                            if (marks < 0 || marks > 10) {
                                System.out.println("Điểm phải từ 0 đến 10.");
                                continue;
                            }
                            break;
                        } catch (InputMismatchException e) {
                            System.out.println("Lỗi: Điểm phải là số!");
                            sc.nextLine(); // Clear buffer
                        }
                    }

                    Student student = new Student(id, name, marks);
                    studentList.add(student);
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Nhập ID cần sửa: ");
                    String editId = sc.nextLine();
                    studentList.edit(editId, sc);
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Nhập ID cần xóa: ");
                    String delId = sc.nextLine();
                    studentList.delete(delId);
                    break;

                case 4:
                    System.out.println("\n--- Tìm kiếm sinh viên ---");
                    System.out.println("1. Linear Search (theo ID)");
                    System.out.println("2. Binary Search (theo điểm, cần sắp xếp giảm)");
                    System.out.print("Chọn thuật toán: ");
                    int searchChoice = -1;
                    try {
                        searchChoice = sc.nextInt();
                    } catch (InputMismatchException e) {
                        System.out.println("Lỗi: Vui lòng nhập số hợp lệ!");
                        sc.nextLine();
                        break;
                    }
                    sc.nextLine();
                    if (searchChoice == 1) {
                        System.out.print("Nhập ID cần tìm: ");
                        String findId = sc.nextLine();
                        int idx2 = studentList.searchByIdLinear(findId);
                        if (idx2 != -1) studentList.list[idx2].display();
                        else System.out.println("Không tìm thấy sinh viên!");
                    } else if (searchChoice == 2) {
                        double searchMarks = -1;
                        while (true) {
                            System.out.print("Nhập điểm cần tìm: ");
                            try {
                                searchMarks = sc.nextDouble();
                                if (searchMarks < 0 || searchMarks > 10) {
                                    System.out.println("Điểm phải từ 0 đến 10.");
                                    continue;
                                }
                                break;
                            } catch (InputMismatchException e) {
                                System.out.println("Lỗi: Điểm phải là số!");
                                sc.nextLine();
                            }
                        }
                        int idx2 = studentList.searchByMarksBinary(searchMarks);
                        if (idx2 != -1) studentList.list[idx2].display();
                        else System.out.println("Không tìm thấy sinh viên!");
                    } else {
                        System.out.println("Lựa chọn không hợp lệ!");
                    }
                    break;

                case 5:
                    System.out.println("\n--- Sắp xếp sinh viên theo điểm ---");
                    System.out.println("1. Bubble Sort");
                    System.out.println("2. Quick Sort");
                    System.out.print("Chọn thuật toán: ");
                    int sortChoice = -1;
                    try {
                        sortChoice = sc.nextInt();
                    } catch (InputMismatchException e) {
                        System.out.println("Lỗi: Vui lòng nhập số hợp lệ!");
                        sc.nextLine();
                        break;
                    }
                    switch (sortChoice) {
                        case 1: studentList.sortByMarksBubble(); break;
                        case 2: studentList.sortByMarksQuick(); break;
                        default: System.out.println("Lựa chọn không hợp lệ!"); break;
                    }
                    break;

                case 6:
                    studentList.displayAll();
                    break;

                case 0:
                    System.out.println("Tạm biệt!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 0);

        sc.close();
    }
}
