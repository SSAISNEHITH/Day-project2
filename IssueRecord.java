public class IssueRecord {

    private int recordId;
    private int memberId;
    private int bookId;
    private String status;

    public IssueRecord(int recordId,
                       int memberId,
                       int bookId,
                       String status) {

        this.recordId = recordId;
        this.memberId = memberId;
        this.bookId = bookId;
        this.status = status;
    }

    public int getRecordId() {
        return recordId;
    }

    public int getMemberId() {
        return memberId;
    }

    public int getBookId() {
        return bookId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}