import java.util.*;

public class ContactManager {

    public static void main(String[] args) {

        HashMap<String, Contact> contacts = new HashMap<>();

        // Step 4: add contacts here
        contacts.put("Ada Lovelace", new Contact("Ada Lovelace", "+1 617 555 0101"));
        contacts.put("Sponge Bob", new Contact("Sponge Bob", "+1 617 555 0102"));
        contacts.put("Mr Crabs", new Contact("Mr Crabs", "+1 617 555 0103"));
        contacts.put("Pika Chu", new Contact("Pika Chu", "+1 617 555 0104"));
        contacts.put("Michael Jackson", new Contact("Michael Jackson", "+1 617 555 0105"));

        // Step 5: look up a contact
        Contact result = contacts.get("Mr Crabs");
        if (result == null) {
            System.out.println("Contact not found.");
        } else {
            System.out.println(result.getName() + " | " + result.getPhone());
        }
        System.out.println("");

        // Step 6: print sorted list
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values());
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));

        System.out.println("=== All Contacts ===");
        for(int i = 0; i < sorted.size(); i++) {
            Contact contact = sorted.get(i);
            System.out.println(contact.getName() + " | " + contact.getPhone());
        }
    }
}
