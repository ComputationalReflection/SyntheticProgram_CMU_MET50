package es.uniovi.reflection.met_50.compliant;

import es.uniovi.reflection.met_50.E;
import es.uniovi.reflection.met_50.SuperClass;
import es.uniovi.reflection.met_50.noncompliant.MET_50_Noncompliant;

public class MET_50_Compliant extends SuperClass{
    public void threeParametersMethod(E e, String s, Integer[] iArray) {
    }

    public static MET_50_Noncompliant createConstructorByIntDoubleBoolean(int i, double d,  boolean b){
        return new MET_50_Noncompliant();
    }

    public static MET_50_Noncompliant createConstructorByIntBooleanDouble(int i, boolean b, double d){
        return new MET_50_Noncompliant();
    }

    public static MET_50_Noncompliant createConstructorByBooleanDoubleInt(boolean b, double d, int i){
        return new MET_50_Noncompliant();
    }

    public void subClassMethod(E e, String s, Integer[] iArray) {
    }

    public static void staticMethodByEIntStringVariable(E e, int i, String... strings) {
    }

    public static void staticMethodByIntEStringVariable(int i, E e, String... strings) {
    }

    public static void staticMethodByIntIntEStringVariable(int i1, int i2, E e, String... strings) {
    }

    public MET_50_Compliant(E e, Integer[] iArray, double d){

    }
    public void fourParametersMethod(String s) {
        //Extract E e, Integer[] iArray and double d to instance's fields
    }

    public void fiveParametersMethod(float f, int i) {
        //Extract E e, Integer[] iArray and double d to instance's fields
    }
}