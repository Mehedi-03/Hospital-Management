package Management;


class Patient {
    int id;
    String name;
    int age;
    String gender;
    String disease;
    Doctor assignedDoctor; // New field

    Patient(int id, String name, int age, String gender, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.disease = disease;
        this.assignedDoctor = null; // initially no doctor
    }

    void display() {
        System.out.println("Patient ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Disease: " + disease);
        if (assignedDoctor != null)
            System.out.println("Assigned Doctor: " + assignedDoctor.name + " (" + assignedDoctor.specialization + ")");
        else
            System.out.println("Assigned Doctor: None");
        System.out.println("----------------------------");
    }
}
