package org.kgromov;

import org.kgromov.person.client.Person;

public class PersonUtils {

    private PersonUtils() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static String personToString(Person person) {
        if (person == null) {
            return "null";
        }
        return "Person{" +
                "id=" + person.getId() +
                ", firstName='" + person.getFirstName() + '\'' +
                ", lastName='" + person.getLastName() + '\'' +
                ", gender='" + person.getGender() + '\'' +
                ", age=" + person.getAge() +
                ", birthDate=" + person.getBirthDate() +
                '}';
    }
}
