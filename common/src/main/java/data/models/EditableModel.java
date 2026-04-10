package data.models;

public interface EditableModel<T> {
    T editOf(T model);
}
