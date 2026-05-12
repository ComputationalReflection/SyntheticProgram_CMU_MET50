package es.uniovi.reflection.met_50.compliant;

import es.uniovi.reflection.met_50.noncompliant.MET_50_CMU_Examples_OverloadedConstructors_Noncompliant;

public class MET_50_CMU_Examples_OverloadedConstructors_Compliant {
    public static MET_50_CMU_Examples_OverloadedConstructors_Noncompliant createCon1(int i, String s) {
        return new MET_50_CMU_Examples_OverloadedConstructors_Noncompliant();
    }
    public static MET_50_CMU_Examples_OverloadedConstructors_Noncompliant createCon2(String s, int i) {
        return new MET_50_CMU_Examples_OverloadedConstructors_Noncompliant();
    }
    public static MET_50_CMU_Examples_OverloadedConstructors_Noncompliant createCon3(Integer i, String s) {
        return new MET_50_CMU_Examples_OverloadedConstructors_Noncompliant();
    }
}
