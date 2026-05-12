package es.uniovi.reflection.met_50.compliant;

import es.uniovi.reflection.met_50.IRenamedOperations;

public class MET_50_Interface_Compliant implements IRenamedOperations<String, Integer> {
    @Override
    public void operateByTUIntBoolean(String t, Integer u, int i, boolean b) {
    }

    @Override
    public void operateByBooleanTUInt(boolean b, String t, Integer u, int i) {
    }

    public void operateByIntBooleanTU(int i, boolean b, String t, Integer u) {
    }
}