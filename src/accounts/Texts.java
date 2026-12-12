package accounts;

public enum Texts {
    CHILD_ACCOUNT_CREATED("\n~~~CHILD ACCOUNT CREATED~~~\n[And it also linked your account!]\n"),
    LINK_REQUEST("\n[Please enter someone's email address and password]"),
    ERRORS("You have already linked / has already linked you.../You can't link yourself..." +
            "/Can't find user.../Minors can't create child accounts...");

    private final String text;
    Texts(String sweText) {this.text = sweText;}

    @Override
    public String toString() {return text;}

    public String pickText(String target,int index) {
        return text.split(target)[index];}
}
