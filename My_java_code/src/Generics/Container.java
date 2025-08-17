package Generics;

import java.util.Vector;

public interface Container<T> {
    void setName(T name);
    T getName();
}
