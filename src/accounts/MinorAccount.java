package accounts;

import java.util.Scanner;

public class MinorAccount extends Account {

    public MinorAccount(String username, String email, String password, String birthYear) {
        super(username, email, password, birthYear);
        this.ageGroup = AgeGroup.MINOR;}

    @Override
    public void createMinorAccount(Scanner scan) {
        System.out.println(Texts.ERRORS.pickText("/",4));}
}