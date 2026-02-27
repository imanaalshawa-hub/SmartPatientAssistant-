/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Medicine {
    // 1. تطبيق مبدأ إخفاء المعلومات بجعل الخصائص Private
    private int medicineID;
    private String medicineName;
    private String manufacturer;
    private String expiryDate;

    // 2. المشيد (Constructor) لتهيئة بيانات الدواء عند إنشائه
    public Medicine(int id, String name, String company, String expiry) {
        this.medicineID = id;
        this.medicineName = name;
        this.manufacturer = company;
        this.expiryDate = expiry;
    }

    // 3. دالة عامة لاسترجاع تفاصيل الدواء (Public Method)
    public String getMedicineDetails() {
        return "كود الدواء: " + medicineID + " | الاسم: " + medicineName + " | المصنع: " + manufacturer;
    }

    // 4. دالة بسيطة لفحص صلاحية الدواء (محاكاة منطقية)
    public boolean checkExpiry() {
        System.out.println("جاري فحص تاريخ الصلاحية للدواء: " + medicineName);
        return true; // تعيد true كمحاكاة لأن الدواء صالح
    }
}
