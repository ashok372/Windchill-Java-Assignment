package question14;

public class Response {

    private String message;
    private String containerCode;
    private String status;

    public Response(String message, String containerCode, String status) {
        this.message = message;
        this.containerCode = containerCode;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public String getContainerCode() {
        return containerCode;
    }

    public String getStatus() {
        return status;
    }
}