public class Magazine implements Printable {
    private String name;
    private int issueNumber;
    private String month;

    public Magazine(String name, int issueNumber, String month) {
        this.name = name;
        this.issueNumber = issueNumber;
        this.month = month;
    }

    @Override
    public void print() {
        System.out.println("Журнал: '" + name + "'");
        System.out.println("   Номер: " + issueNumber);
        System.out.println("   Месяц: " + month);
    }

    public String getName() {
        return name;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public String getMonth() {
        return month;
    }
}