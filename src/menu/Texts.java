package menu;

public enum Texts {
    MENU("~~~Tree Link Login Security Tester~~~/\n[Create account: 1] [Login: 2] [Quit: 3]" +
            "\nEnter: / is now logged in!/You're logged out!"),
    CREATE_ACCOUNT("\nUsername: /Email: /Password: /Birth Year: "),
    CREATE_OR_DISCARD("[Create account: /yes]\n[Discard and exit: enter]\nEnter: "),
    ACCOUNT_CREATED("\n~~~ACCOUNT CREATED~~~\n"),
    LOGIN("\nEmail: //Password: //[Keep login: enter]\n[Finish login: /done]\nEnter: "),
    TREE_LINK_DETECTED("\n~~~~~~~~TREE LINK DETECTED~~~~~~~~\n[Multiple correct logins required]"),
    LOGIN_MENU("\n[Create child account: 1]" +
            "\n[Link someone for safer login: 2]\n[Logout: 3]\nEnter: "),
    ERRORS("Username already taken.../Email already taken...\n/You aren't over 18.../You aren't under 18.../Incorrect login(s).../Wrong input...");

    private final String text;
    Texts(String sweText) {this.text = sweText;}

    @Override
    public String toString() {return text;}

    public String pickText(String target,int index) {
        return text.split(target)[index];}
}
