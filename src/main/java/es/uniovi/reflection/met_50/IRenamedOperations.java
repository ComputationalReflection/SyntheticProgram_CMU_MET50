package es.uniovi.reflection.met_50;

public interface IRenamedOperations<T, U> {
    public void operateByTUIntBoolean(T t, U u, int i, boolean b);

    public void operateByBooleanTUInt(boolean b, T t, U u, int i);
}