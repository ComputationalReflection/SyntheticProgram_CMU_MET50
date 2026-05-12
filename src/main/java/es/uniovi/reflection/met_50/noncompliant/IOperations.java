package es.uniovi.reflection.met_50.noncompliant;

public interface IOperations<T, U> {
    public void operate(T t, U u, int i, boolean b);

    public void operate(boolean b, T t, U u, int i);
}