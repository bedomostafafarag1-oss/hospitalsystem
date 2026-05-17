/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalsystem;

import javax.swing.*;
import java.awt.*;

public class HospitalGUI {

    private Hospitalsys hospital;

    // =========================================
    // CONSTRUCTOR
    // =========================================

    public HospitalGUI() {

        hospital = new Hospitalsys();

        JFrame frame = new JFrame("Hospital Management System");

        frame.setSize(700, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        frame.setLayout(new GridLayout(6, 1, 10, 10));

        JButton doctorsBtn = new JButton("Doctors");
        JButton nursesBtn = new JButton("Nurses");
        JButton patientsBtn = new JButton("Patients");
        JButton departmentsBtn = new JButton("Departments");
        JButton appointmentsBtn = new JButton("Appointments");
        JButton exitBtn = new JButton("Exit");

        frame.add(doctorsBtn);
        frame.add(nursesBtn);
        frame.add(patientsBtn);
        frame.add(departmentsBtn);
        frame.add(appointmentsBtn);
        frame.add(exitBtn);

        doctorsBtn.addActionListener(e -> doctorsMenu());
        nursesBtn.addActionListener(e -> nursesMenu());
        patientsBtn.addActionListener(e -> patientsMenu());
        departmentsBtn.addActionListener(e -> departmentsMenu());
        appointmentsBtn.addActionListener(e -> appointmentsMenu());

        exitBtn.addActionListener(e -> System.exit(0));

        frame.setVisible(true);
    }

    // =========================================
    // DOCTORS MENU
    // =========================================

    private void doctorsMenu() {

        String[] options = {
                "Add Doctor",
                "Remove Doctor",
                "Search Doctor",
                "Display Doctors"
        };

        int choice = JOptionPane.showOptionDialog(
                null,
                "Doctors Menu",
                "Doctors",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        switch (choice) {

            case 0:

                try {

                    int id = Integer.parseInt(
                            JOptionPane.showInputDialog("Doctor ID")
                    );

                    String name =
                            JOptionPane.showInputDialog("Name");

                    int age = Integer.parseInt(
                            JOptionPane.showInputDialog("Age")
                    );

                    String gender =
                            JOptionPane.showInputDialog("Gender");

                    String specialization =
                            JOptionPane.showInputDialog("Specialization");

                    double salary = Double.parseDouble(
                            JOptionPane.showInputDialog("Salary")
                    );

                    String level =
                            JOptionPane.showInputDialog("Job Level");

                    Doctor d = new Doctor(
                            id,
                            name,
                            gender,
                            age,
                            specialization,
                            salary,
                            level
                    );

                    hospital.addDoctor(d);

                    JOptionPane.showMessageDialog(
                            null,
                            "Doctor Added Successfully"
                    );

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid Input"
                    );
                }

                break;

            case 1:

                try {

                    int id = Integer.parseInt(
                            JOptionPane.showInputDialog("Doctor ID")
                    );

                    hospital.removeDoctor(id);

                    JOptionPane.showMessageDialog(
                            null,
                            "Doctor Removed"
                    );

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid Input"
                    );
                }

                break;

            case 2:

                try {

                    int id = Integer.parseInt(
                            JOptionPane.showInputDialog("Doctor ID")
                    );

                    Doctor d = hospital.searchDoctor(id);

                    if (d != null) {

                        String info =
                                "========== DOCTOR ==========\n\n" +
                                "ID: " + d.getId() + "\n" +
                                "Name: " + d.getName() + "\n" +
                                "Age: " + d.getAge() + "\n" +
                                "Gender: " + d.getGender() + "\n" +
                                "Specialization: " + d.getSpecialization() + "\n" +
                                "Salary: " + d.getSalary() + "\n" +
                                "Job Level: " + d.getJobLevel();

                        JOptionPane.showMessageDialog(
                                null,
                                info
                        );

                    } else {

                        JOptionPane.showMessageDialog(
                                null,
                                "Doctor Not Found"
                        );
                    }

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid Input"
                    );
                }

                break;

            case 3:

                StringBuilder doctors =
                        new StringBuilder();

                for (Doctor d :
                        hospital.getDoctorsList()) {

                    doctors.append(
                            "========== DOCTOR ==========\n"
                    );

                    doctors.append("ID: ")
                            .append(d.getId())
                            .append("\n");

                    doctors.append("Name: ")
                            .append(d.getName())
                            .append("\n");

                    doctors.append("Age: ")
                            .append(d.getAge())
                            .append("\n");

                    doctors.append("Gender: ")
                            .append(d.getGender())
                            .append("\n");

                    doctors.append("Specialization: ")
                            .append(d.getSpecialization())
                            .append("\n");

                    doctors.append("Salary: ")
                            .append(d.getSalary())
                            .append("\n");

                    doctors.append("Job Level: ")
                            .append(d.getJobLevel())
                            .append("\n\n");
                }

                JOptionPane.showMessageDialog(
                        null,
                        doctors.toString()
                );

                break;
        }
    }

    // =========================================
    // NURSES MENU
    // =========================================

    private void nursesMenu() {

        String[] options = {
                "Add Nurse",
                "Remove Nurse",
                "Search Nurse",
                "Display Nurses"
        };

        int choice = JOptionPane.showOptionDialog(
                null,
                "Nurses Menu",
                "Nurses",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        switch (choice) {

            case 0:

                try {

                    int id = Integer.parseInt(
                            JOptionPane.showInputDialog("Nurse ID")
                    );

                    String name =
                            JOptionPane.showInputDialog("Name");

                    int age = Integer.parseInt(
                            JOptionPane.showInputDialog("Age")
                    );

                    String gender =
                            JOptionPane.showInputDialog("Gender");

                    String shift =
                            JOptionPane.showInputDialog("Shift");

                    int exp = Integer.parseInt(
                            JOptionPane.showInputDialog("Experience")
                    );

                    Nurse n = new Nurse(
                            id,
                            name,
                            gender,
                            age,
                            shift,
                            exp
                    );

                    hospital.addNurse(n);

                    JOptionPane.showMessageDialog(
                            null,
                            "Nurse Added"
                    );

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid Input"
                    );
                }

                break;

            case 1:

                try {

                    int id = Integer.parseInt(
                            JOptionPane.showInputDialog("Nurse ID")
                    );

                    hospital.removeNurse(id);

                    JOptionPane.showMessageDialog(
                            null,
                            "Nurse Removed"
                    );

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid Input"
                    );
                }

                break;

            case 2:

                try {

                    int id = Integer.parseInt(
                            JOptionPane.showInputDialog("Nurse ID")
                    );

                    Nurse n = hospital.searchNurse(id);

                    if (n != null) {

                        String info =
                                "========== NURSE ==========\n\n" +
                                "ID: " + n.getId() + "\n" +
                                "Name: " + n.getName() + "\n" +
                                "Age: " + n.getAge() + "\n" +
                                "Gender: " + n.getGender() + "\n" +
                                "Shift: " + n.getShift() + "\n" +
                                "Experience: " + n.getYearsOfExperience();

                        JOptionPane.showMessageDialog(
                                null,
                                info
                        );

                    } else {

                        JOptionPane.showMessageDialog(
                                null,
                                "Nurse Not Found"
                        );
                    }

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid Input"
                    );
                }

                break;

            case 3:

                StringBuilder nurses =
                        new StringBuilder();

                for (Nurse n :
                        hospital.getNursesList()) {

                    nurses.append(
                            "========== NURSE ==========\n"
                    );

                    nurses.append("ID: ")
                            .append(n.getId())
                            .append("\n");

                    nurses.append("Name: ")
                            .append(n.getName())
                            .append("\n");

                    nurses.append("Age: ")
                            .append(n.getAge())
                            .append("\n");

                    nurses.append("Gender: ")
                            .append(n.getGender())
                            .append("\n");

                    nurses.append("Shift: ")
                            .append(n.getShift())
                            .append("\n");

                    nurses.append("Experience: ")
                            .append(n.getYearsOfExperience())
                            .append("\n\n");
                }

                JOptionPane.showMessageDialog(
                        null,
                        nurses.toString()
                );

                break;
        }
    }

    // =========================================
    // PATIENTS MENU
    // =========================================

    private void patientsMenu() {

        String[] options = {
                "Add Patient",
                "Remove Patient",
                "Search Patient",
                "Display Patients"
        };

        int choice = JOptionPane.showOptionDialog(
                null,
                "Patients Menu",
                "Patients",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        switch (choice) {

            case 0:

                try {

                    int id = Integer.parseInt(
                            JOptionPane.showInputDialog("Patient ID")
                    );

                    String name =
                            JOptionPane.showInputDialog("Name");

                    int age = Integer.parseInt(
                            JOptionPane.showInputDialog("Age")
                    );

                    String gender =
                            JOptionPane.showInputDialog("Gender");

                    String disease =
                            JOptionPane.showInputDialog("Disease");

                    String blood =
                            JOptionPane.showInputDialog("Blood Type");

                    String allergies =
                            JOptionPane.showInputDialog("Allergies");

                    String diagnosis =
                            JOptionPane.showInputDialog("Diagnosis");

                    MedicalRecord mr =
                            new MedicalRecord(
                                    blood,
                                    allergies,
                                    diagnosis
                            );

                    Patient p = new Patient(
                            id,
                            name,
                            gender,
                            age,
                            disease,
                            mr
                    );

                    hospital.addPatient(p);

                    JOptionPane.showMessageDialog(
                            null,
                            "Patient Added"
                    );

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid Input"
                    );
                }

                break;

            case 1:

                try {

                    int id = Integer.parseInt(
                            JOptionPane.showInputDialog("Patient ID")
                    );

                    hospital.removePatient(id);

                    JOptionPane.showMessageDialog(
                            null,
                            "Patient Removed"
                    );

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid Input"
                    );
                }

                break;

            case 2:

                try {

                    int id = Integer.parseInt(
                            JOptionPane.showInputDialog("Patient ID")
                    );

                    Patient p =
                            hospital.searchPatient(id);

                    if (p != null) {

                        String info =
                                "========== PATIENT ==========\n\n" +
                                "ID: " + p.getId() + "\n" +
                                "Name: " + p.getName() + "\n" +
                                "Age: " + p.getAge() + "\n" +
                                "Gender: " + p.getGender() + "\n" +
                                "Disease: " + p.getDisease();

                        JOptionPane.showMessageDialog(
                                null,
                                info
                        );

                    } else {

                        JOptionPane.showMessageDialog(
                                null,
                                "Patient Not Found"
                        );
                    }

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid Input"
                    );
                }

                break;

            case 3:

                StringBuilder patients =
                        new StringBuilder();

                for (Patient p :
                        hospital.getPatientsList()) {

                    patients.append(
                            "========== PATIENT ==========\n"
                    );

                    patients.append("ID: ")
                            .append(p.getId())
                            .append("\n");

                    patients.append("Name: ")
                            .append(p.getName())
                            .append("\n");

                    patients.append("Age: ")
                            .append(p.getAge())
                            .append("\n");

                    patients.append("Gender: ")
                            .append(p.getGender())
                            .append("\n");

                    patients.append("Disease: ")
                            .append(p.getDisease())
                            .append("\n\n");
                }

                JOptionPane.showMessageDialog(
                        null,
                        patients.toString()
                );

                break;
        }
    }

    // =========================================
    // DEPARTMENTS MENU
    // =========================================

    private void departmentsMenu() {

        String[] options = {
                "Add Department",
                "Display Departments"
        };

        int choice = JOptionPane.showOptionDialog(
                null,
                "Departments Menu",
                "Departments",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        switch (choice) {

            case 0:

                String name =
                        JOptionPane.showInputDialog(
                                "Department Name"
                        );

                Department d =
                        new Department(name);

                hospital.addDepartment(d);

                JOptionPane.showMessageDialog(
                        null,
                        "Department Added"
                );

                break;

            case 1:

                StringBuilder departments =
                        new StringBuilder();

                for (Department dep :
                        hospital.getDepartmentsList()) {

                    departments.append(
                            "Department Name: "
                    );

                    departments.append(
                            dep.getDepartmentName()
                    );

                    departments.append("\n\n");
                }

                JOptionPane.showMessageDialog(
                        null,
                        departments.toString()
                );

                break;
        }
    }

    // =========================================
    // APPOINTMENTS MENU
    // =========================================

    private void appointmentsMenu() {

        String[] options = {
                "Add Appointment",
                "Display Appointments"
        };

        int choice = JOptionPane.showOptionDialog(
                null,
                "Appointments Menu",
                "Appointments",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
        );

        switch (choice) {

            case 0:

                try {

                    int id = Integer.parseInt(
                            JOptionPane.showInputDialog(
                                    "Appointment ID"
                            )
                    );

                    int patientId = Integer.parseInt(
                            JOptionPane.showInputDialog(
                                    "Patient ID"
                            )
                    );

                    int doctorId = Integer.parseInt(
                            JOptionPane.showInputDialog(
                                    "Doctor ID"
                            )
                    );

                    Patient p =
                            hospital.searchPatient(patientId);

                    Doctor d =
                            hospital.searchDoctor(doctorId);

                    if (p == null || d == null) {

                        JOptionPane.showMessageDialog(
                                null,
                                "Invalid IDs"
                        );

                        return;
                    }

                    String date =
                            JOptionPane.showInputDialog(
                                    "Date"
                            );

                    String time =
                            JOptionPane.showInputDialog(
                                    "Time"
                            );

                    Appointment a =
                            new Appointment(
                                    id,
                                    p,
                                    d,
                                    date,
                                    time
                            );

                    hospital.createAppointment(a);

                    JOptionPane.showMessageDialog(
                            null,
                            "Appointment Added"
                    );

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Invalid Input"
                    );
                }

                break;

            case 1:

                StringBuilder appointments =
                        new StringBuilder();

                for (Appointment a :
                        hospital.getAppointmentsList()) {

                    appointments.append(
                            "====== APPOINTMENT ======\n"
                    );

                    appointments.append("Appointment ID: ")
                            .append(a.getAppointmentId())
                            .append("\n");

                    appointments.append("Patient: ")
                            .append(a.getPatient().getName())
                            .append("\n");

                    appointments.append("Doctor: ")
                            .append(a.getDoctor().getName())
                            .append("\n");

                    appointments.append("Date: ")
                            .append(a.getDate())
                            .append("\n");

                    appointments.append("Time: ")
                            .append(a.getTime())
                            .append("\n\n");
                }

                JOptionPane.showMessageDialog(
                        null,
                        appointments.toString()
                );

                break;
        }
    }

    // =========================================
    // MAIN
    // =========================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new HospitalGUI();
        });
    }
}