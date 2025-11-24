/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

/**
 *
 * @author Admin
 */


// StudentList.java
import java.util.Scanner;
import java.util.InputMismatchException;

public class StudentList {
    Student[] list;
    int size;
    int capacity;

    public StudentList(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.list = new Student[capacity];
    }

    // Thêm sinh viên và kiểm tra ID trùng
    public boolean add(Student s) {
        if (size == capacity) {
            System.out.println("Danh sách đầy!");
            return false;
        }

        // Kiểm tra trùng lặp ID
        for (int i = 0; i < size; i++) {
            if (list[i].id.equals(s.id)) {
                System.out.println("ID đã tồn tại! Không thể thêm sinh viên.");
                return false;
            }
        }

        list[size++] = s;
        System.out.println("Thêm sinh viên thành công!");
        return true;
    }

    // Sửa thông tin sinh viên theo ID
    public void edit(String id, Scanner sc) {
        int index = searchByIdLinear(id);
        if (index == -1) {
            System.out.println("Không tìm thấy sinh viên!");
            return;
        }
        sc.nextLine();
        System.out.print("Nhập tên mới: ");
        list[index].name = sc.nextLine();

        double newMarks = -1;
        while (true) { // Xử lý lỗi nhập điểm
            System.out.print("Nhập điểm mới: ");
            try {
                newMarks = sc.nextDouble();
                if (newMarks < 0 || newMarks > 10) {
                    System.out.println("Điểm phải từ 0 đến 10.");
                    continue;
                }
                break;
            } catch (InputMismatchException e) {
                System.out.println("Lỗi: Điểm phải là số!");
                sc.nextLine(); // Clear buffer
            }
        }
        list[index].marks = newMarks;
        list[index].updateRank();
        System.out.println("Cập nhật thành công!");
    }

    // Xóa sinh viên theo ID
    public void delete(String id) {
        int index = searchByIdLinear(id);
        if (index == -1) {
            System.out.println("Không tìm thấy sinh viên!");
            return;
        }
        for (int i = index; i < size - 1; i++) {
            list[i] = list[i + 1];
        }
        size--;
        System.out.println("Đã xóa sinh viên có ID: " + id);
    }

    // Hiển thị tất cả sinh viên
    public void displayAll() {
        if (size == 0) {
            System.out.println("Danh sách trống!");
            return;
        }
        System.out.printf("%-10s %-20s %-10s %-10s\n", "ID", "Name", "Marks", "Rank");
        for (int i = 0; i < size; i++) {
            list[i].display();
        }
    }

    // Tìm kiếm sinh viên theo ID (Linear Search)
    public int searchByIdLinear(String id) {
        long start = System.nanoTime();
        for (int i = 0; i < size; i++) {
            if (list[i].id.equalsIgnoreCase(id)) {
                long end = System.nanoTime();
                System.out.println("Linear Search (O(n)) - Thời gian: " + (end - start) + " ns");
                return i;
            }
        }
        long end = System.nanoTime();
        System.out.println("Linear Search (O(n)) - Thời gian: " + (end - start) + " ns");
        return -1;
    }

    // Tìm kiếm sinh viên theo điểm (Binary Search)
    public int searchByMarksBinary(double marks) {
        sortByMarksQuick(); // Đảm bảo sắp xếp trước khi Binary Search
        long start = System.nanoTime();
        int left = 0, right = size - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (list[mid].marks == marks) {
                long end = System.nanoTime();
                System.out.println("Binary Search (O(log n)) - Thời gian: " + (end - start) + " ns");
                return mid;
            } else if (list[mid].marks < marks) left = mid + 1;
            else right = mid - 1;
        }
        long end = System.nanoTime();
        System.out.println("Binary Search (O(log n)) - Thời gian: " + (end - start) + " ns");
        return -1;
    }

    // ----------------- Sắp xếp -----------------
    public void sortByMarksBubble() {
        long start = System.nanoTime();
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (list[j].marks < list[j + 1].marks) {
                    Student temp = list[j];
                    list[j] = list[j + 1];
                    list[j + 1] = temp;
                }
            }
        }
        long end = System.nanoTime();
        System.out.println("Bubble Sort (O(n^2)) - Thời gian: " + (end - start) + " ns");
    }

    public void sortByMarksQuick() {
        long start = System.nanoTime();
        quickSort(0, size - 1);
        long end = System.nanoTime();
        System.out.println("Quick Sort (O(n log n)) - Thời gian: " + (end - start) + " ns");
    }

    private void quickSort(int low, int high) {
        if (low < high) {
            int pi = partition(low, high);
            quickSort(low, pi - 1);
            quickSort(pi + 1, high);
        }
    }

    private int partition(int low, int high) {
        Student pivot = list[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (list[j].marks >= pivot.marks) {
                i++;
                Student temp = list[i];
                list[i] = list[j];
                list[j] = temp;
            }
        }
        Student temp = list[i + 1];
        list[i + 1] = list[high];
        list[high] = temp;
        return i + 1;
    }
}
