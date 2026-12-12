package accounts;

import java.util.Scanner;
import static menu.Menu.createAccount;

public class AdultAccount extends Account {

    public AdultAccount(String username,String email, String password, String birthYear) {
        super(username, email, password, birthYear);
        this.ageGroup = AgeGroup.ADULT;}

    @Override
    public void createMinorAccount(Scanner scan) {
        Account newAccount = createAccount(scan, AgeGroup.MINOR);
        if (newAccount != null) {newAccount.linkedAccounts.add(this);
            System.out.println(Texts.CHILD_ACCOUNT_CREATED.toString()+newAccount);}}
}
