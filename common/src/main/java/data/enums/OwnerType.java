package data.enums;

public enum OwnerType {

    USERS("Users"),
    QUEUES("Queues");

    final String name;

    OwnerType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

}