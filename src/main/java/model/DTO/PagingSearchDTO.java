package model.DTO;

public class PagingSearchDTO {
    private String keyword;
    private String sortField;
    private String orderField;
    private int pageIndex;
    private int pageSize;

    public PagingSearchDTO() {
    }

    public PagingSearchDTO(String keyword, String orderField, String sortField, int pageIndex, int pageSize) {
        this.keyword = keyword;
        this.orderField = orderField;
        this.sortField = sortField;
        this.pageIndex = pageIndex;
        this.pageSize = pageSize;
    }

    public int getOffset() {
        return  (pageIndex - 1) * pageSize;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public String getOrderField() {
        return orderField;
    }

    public void setOrderField(String orderField) {
        this.orderField = orderField;
    }

    public int getPageIndex() {
        return pageIndex;
    }

    public void setPageIndex(int pageIndex) {
        this.pageIndex = pageIndex;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public String getSortField() {
        return sortField;
    }

    public void setSortField(String sortField) {
        this.sortField = sortField;
    }
}
