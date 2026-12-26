package com.hostelhub.automation.base;

/**
 * Thread-safe store holding dynamically signed-up QA accounts across tests in the same run.
 */
public final class TestAccountStore {

    public record Account(String name, String email, String phone, String password, String propertyName) {
    }

    private static volatile Account studentAccount;
    private static volatile Account ownerAccount;
    private static volatile Account wardenAccount;

    private TestAccountStore() {
    }

    public static synchronized Account getStudent() {
        return studentAccount;
    }

    public static synchronized void setStudent(Account account) {
        studentAccount = account;
    }

    public static synchronized Account getOwner() {
        return ownerAccount;
    }

    public static synchronized void setOwner(Account account) {
        ownerAccount = account;
    }

    public static synchronized Account getWarden() {
        return wardenAccount;
    }

    public static synchronized void setWarden(Account account) {
        wardenAccount = account;
    }
}

