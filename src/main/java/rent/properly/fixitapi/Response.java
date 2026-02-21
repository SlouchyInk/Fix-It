package rent.properly.fixitapi;

import lombok.Data;

import java.util.List;

@Data
public class Response<T> {
    private List<T> content;
    private int pageNo;
    private int pageSize;
    private int totalPages;
    private long totalElements;
    private boolean last;
}
