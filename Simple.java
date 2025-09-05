import java.util.*;

class Contact {
    private String name;
    private String phone;
    private String email;

    public Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }

    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "Name: " + name + ", Phone: " + phone + ", Email: " + email;
    }
}

class ContactManager {
    private ArrayList<Contact> contacts = new ArrayList<>();

    public void addContact(String name, String phone, String email) {
        for (Contact c : contacts) {
            if (c.getPhone().equals(phone)) {
                System.out.println("❌ Duplicate phone not allowed!");
                return;
            }
        }
        contacts.add(new Contact(name, phone, email));
        System.out.println("✅ Contact added.");
    }

    public void listContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
            return;
        }
        for (Contact c : contacts) {
            System.out.println(c);
        }
    }

    public void updateContact(String name, String newPhone, String newEmail) {
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) {
                c.setPhone(newPhone);
                c.setEmail(newEmail);
                System.out.println("✅ Contact updated.");
                return;
            }
        }
        System.out.println("❌ Contact not found.");
    }

    public void deleteContact(String name) {
        Iterator<Contact> it = contacts.iterator();
        while (it.hasNext()) {
            Contact c = it.next();
            if (c.getName().equalsIgnoreCase(name)) {
                it.remove();
                System.out.println("✅ Contact deleted.");
                return;
            }
        }
        System.out.println("❌ Contact not found.");
    }

    public void searchContact(String keyword) {
        boolean found = false;
        for (Contact c : contacts) {
            if (c.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                c.getPhone().contains(keyword) ||
                c.getEmail().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(c);
                found = true;
            }
        }
        if (!found) System.out.println("❌ No matching contact found.");
    }
}

public class Simple {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ContactManager manager = new ContactManager();

            while (true) {
                System.out.println("\n===== Contact Management =====");
                System.out.println("1. Add Contact");
                System.out.println("2. View All Contacts");
                System.out.println("3. Update Contact");
                System.out.println("4. Delete Contact");
                System.out.println("5. Search Contact");
                System.out.println("6. Exit");
                System.out.print("Choose: ");

                int choice = sc.nextInt();
                sc.nextLine(); 

                switch (choice) {
                    case 1:
                        System.out.print("Enter name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter phone: ");
                        String phone = sc.nextLine();
                        System.out.print("Enter email: ");
                        String email = sc.nextLine();
                        manager.addContact(name, phone, email);
                        break;

                    case 2:
                        manager.listContacts();
                        break;

                    case 3:
                        System.out.print("Enter the name to update: ");
                        String uName = sc.nextLine();
                        System.out.print("Enter the new phone: ");
                        String uPhone = sc.nextLine();
                        System.out.print("Enter the new email: ");
                        String uEmail = sc.nextLine();
                        manager.updateContact(uName, uPhone, uEmail);
                        break;

                    case 4:
                        System.out.print("Enter the name to delete: ");
                        String dName = sc.nextLine();
                        manager.deleteContact(dName);
                        break;

                    case 5:
                        System.out.print("Enter keyword: ");
                        String keyword = sc.nextLine();
                        manager.searchContact(keyword);
                        break;

                    case 6:
                        System.out.println("Exiting... Goodbye!");
                        return;

                    default:
                        System.out.println("❌ Invalid choice!");
                }
            }
        }
    }
}

