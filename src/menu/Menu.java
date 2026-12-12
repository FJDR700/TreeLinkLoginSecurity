package menu;

import accounts.*;
import java.time.LocalDateTime;
import java.util.*;

public class Menu {

    private static List<Account> database = new ArrayList<>();

    public static Account createAccount(Scanner scan, AgeGroup ageGroup) {
        boolean verified = false;
        String[] info = {"","","",""};
        while(info[0].trim().isBlank()) {
            System.out.print(Texts.CREATE_ACCOUNT.pickText("/",0));
            info[0] = scan.nextLine();
            for (var d : database) {if (d.getUsername().equals(info[0])) {
                System.out.println(Texts.ERRORS.pickText("/",0)); info[0] = "";}}}
        while(!info[1].matches("\\S+@\\S+\\.\\S+")) {
            System.out.print(Texts.CREATE_ACCOUNT.pickText("/",1));
            info[1] = scan.nextLine();
            for (var d : database) {if (d.getEmail().equals(info[1])) {
                System.out.println(Texts.ERRORS.pickText("/",1)); info[1] = "";}}}
        while(!info[2].matches("\\S+")&& info[2].length() < 9) {
            System.out.print(Texts.CREATE_ACCOUNT.pickText("/",2));
            info[2] = scan.nextLine();}
        while (!verified) {
            while (!info[3].matches("[0-9]{4}")) {
                System.out.print(Texts.CREATE_ACCOUNT.pickText("/",3));
                info[3] = scan.nextLine();}
            int age = (LocalDateTime.now().getYear()-Integer.parseInt(info[3]));
            switch (ageGroup) {
                case ADULT -> { if (age >= 18) {
                        database.add(new AdultAccount(info[0], info[1], info[2], info[3])); verified = true;}
                    else {info[3] = ""; System.out.println(Texts.ERRORS.pickText("/",2));}}
                case MINOR -> { if (age < 18) {
                        database.add(new MinorAccount(info[0], info[1], info[2], info[3])); verified = true;}
                    else {info[3] = ""; System.out.println(Texts.ERRORS.pickText("/",3));}}
            }
        }
        System.out.print(Texts.CREATE_OR_DISCARD);
        if (!scan.nextLine().equalsIgnoreCase("/yes"))
        {database.removeLast(); return null;}
        return database.getLast();
    }

    public static List<Account> getDatabase() {return database;}

    public static Account login(Scanner scan, List<Account> accounts) {
        String[] info = {"",""};
        if (!accounts.isEmpty()) {
            while(!info[0].matches("\\S+@\\S+\\.\\S+")) {
                System.out.print(Texts.LOGIN.pickText("//",0));
                info[0] = scan.nextLine();}
            while(!info[1].matches("\\S+")&& info[1].length() < 9) {
                System.out.print(Texts.LOGIN.pickText("//",1));
                info[1] = scan.nextLine();}
            for (var a : accounts) { if (a.getEmail().equals(info[0]) &&
                    a.getPassword().equals(info[1]) && !a.isLoggedIn())
                {a.login(true); return multiLogin(scan, a);}}
        }return null;
    }

    private static Account multiLogin(Scanner scan, Account account) {
        List<Account> verified = new ArrayList<>();
        if (!account.getLinkedAccounts().isEmpty()){int count = 0;
            System.out.println(Texts.TREE_LINK_DETECTED);
            while (true) {++count; if (Menu.login(scan, account.getLinkedAccounts()) != null)
                    try {verified.add(account.getLinkedAccounts().get(count-1));}
                catch (Exception e) {verified.add(null);} else verified.add(null);
                System.out.print(Texts.LOGIN.pickText("//",2));
                if (scan.nextLine().equalsIgnoreCase("/done")) break;}}
        for (var out : account.getLinkedAccounts()) {out.login(false);} account.login(false);
        if (!account.getLinkedAccounts().equals(verified)) return null;
        return account;
    }

    public static void menu(Scanner scan){
        System.out.println(Texts.MENU.pickText("/",0));
        while (true) {;
            Account myAccount = null;
            System.out.print(Texts.MENU.pickText("/",1));
            switch (scan.nextLine()) {
                case "1" -> {Account newAccount= createAccount(scan, AgeGroup.ADULT);
                    if (newAccount != null) System.out.println(Texts.ACCOUNT_CREATED.toString()+newAccount);}
                case "2" -> {myAccount = login(scan, database);
                    if (myAccount != null) System.out.println(myAccount.getUsername()+
                            Texts.MENU.pickText("/",2));
                    else System.out.println(Texts.ERRORS.pickText("/",4));}
                case "3" -> System.exit(0);
                default -> System.out.println(Texts.ERRORS.pickText("/",5));}
            while (myAccount != null) {
                System.out.print(Texts.LOGIN_MENU);
                switch (scan.nextLine()) {
                    case "1" -> myAccount.createMinorAccount(scan);
                    case "2" -> myAccount.linkAccount(scan);
                    case "3" -> {myAccount = null;System.out.println(Texts.MENU.pickText("/",3));}
                }
            }
        }
    }
}
