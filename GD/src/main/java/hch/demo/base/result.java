package hch.demo.base;

public class result {
    private int code;
    private String message;
    private Object data;

    public result(int code, String message, Object data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public static result success(Object data){
        return new result(1,"success",data);
    }
    public static result success(){
        return new result(1,"success",null);
    }
    public static result error(String mess){
        return new result(0,mess,null);
    }
}
