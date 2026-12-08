package org.example.thuan.paging;

import java.util.List;
import java.util.function.Function;

public class Page<T> {
    private final List<T> content;
    private final PageRequest request;
    private final long totalElements;

    public Page(List<T> content, PageRequest request, long totalElements) {
        this.content = content;
        this.request = request;
        this.totalElements = totalElements;
    }

    public <R> Page<R> map(Function<T, R> mapper) {
        return new Page<>(content.stream().map(mapper).toList(), request, totalElements);
    }

    public List<T> getContent() {
        return content;
    }

    public int getPage() {
        return request.getPage();
    }

    public int getSize() {
        return request.getSize();
    }

    public int getOffset() {
        return request.getOffset();
    }

    public long getTotalElements() {
        return totalElements;
    }

    public int getTotalPages() {
        return (int) Math.max(1, (totalElements + getSize() - 1) / getSize());
    }

    public boolean isFirst() {
        return getPage() <= 1;
    }

    public boolean isLast() {
        return getPage() >= getTotalPages();
    }
}
