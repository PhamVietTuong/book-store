package model.DTO;

import java.util.List;

public class Page<T> {
    private List<T> data;
    private int totalPage;
    private int currentPage;
    private int totalItem;

    public Page(List<T> data, int currentPage, int totalItem, int pageSize) {
        this.currentPage = currentPage;
        this.data = data;
        this.totalItem = totalItem;
        this.totalPage = (int) Math.ceil((double) totalItem/pageSize);
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public List<T> getData() {
        return data;
    }

    public int getTotalItem() {
        return totalItem;
    }

    public int getTotalPage() {
        return totalPage;
    }
}
