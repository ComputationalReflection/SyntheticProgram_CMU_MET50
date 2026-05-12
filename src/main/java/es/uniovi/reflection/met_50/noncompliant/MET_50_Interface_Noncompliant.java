package es.uniovi.reflection.met_50.noncompliant;

public class MET_50_Interface_Noncompliant implements IOperations<String, Integer> {
    @Override
    public void operate(String t, Integer u, int i, boolean b) {
    }

    @Override
    public void operate(boolean b, String t, Integer u, int i) {
    }

    public void operate(int i, boolean b, String t, Integer u) {
    }
}