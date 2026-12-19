package in.rslrj.crudDtodemo.dto;

import java.time.LocalDateTime;

public class ExceptionResponseDto {

    private String error;
    private String message;
    private String path;
    private LocalDateTime timestamp;


    public ExceptionResponseDto(LocalDateTime timestamp, String path, String message, int status, String error) {
        this.timestamp = timestamp;
        this.path = path;
        this.message = message;
        this.status = status;
        this.error = error;
    }


    private int status;

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }


}
