package accounts;

import menu.Menu;
import java.util.*;

public abstract class Account implements ChangeInfo {
    protected String email, password, username, birthYear;
    protected boolean loggedIn = false;
    protected AgeGroup ageGroup;
    protected List<Account> linkedAccounts = new ArrayList<>();

    protected Account(String username, String email, String password, String birthYear) {

        this.username = username.trim(); this.password = password.trim();
        this.email = email; this.birthYear = birthYear;
    }

    public void linkAccount(Scanner scan) {
        System.out.println(Texts.LINK_REQUEST);
        Account found = Menu.login(scan,Menu.getDatabase());
        if (found != null)
            if (!found.equals(this))
                if (!found.getLinkedAccounts().contains(this))
                    if (!this.getLinkedAccounts().contains(found)) {
                        System.out.println("You linked "+found.getUsername()); linkedAccounts.add(found);}
        else System.out.println(Texts.ERRORS.pickText("/",0)+found.getUsername()+"...");
        else System.out.println(found.getUsername() + Texts.ERRORS.pickText("/",1));
        else System.out.println(Texts.ERRORS.pickText("/",2));
        else System.out.println(Texts.ERRORS.pickText("/",3));
    }

    public List<Account> getLinkedAccounts() {return linkedAccounts;}
    public void login(boolean login) {loggedIn = login;}
    public boolean isLoggedIn() {return loggedIn;}
    public String getUsername() {return username;}
    public String getPassword() {return password;}
    public String getEmail() {return email;}

    @Override
    public String toString() {
        return "Username: " + username + "\nEmail: " + email + "\nPassword: " + password +
                "\nBirth Year: " + birthYear + "\nAge group: " + ageGroup;
    }
}
