package es.uniovi.reflection.met_50.noncompliant;

import es.uniovi.reflection.met_50.SuperClass;
import es.uniovi.reflection.met_50.E;

public class MET_50_Noncompliant extends SuperClass{
    public MET_50_Noncompliant(){
    }

    public MET_50_Noncompliant(int i, double d,  boolean b){
    }

    public MET_50_Noncompliant(int i, boolean b, double d){
    }

    public MET_50_Noncompliant(boolean b, double d, int i){
    }

    public void superClassMethod(E e, String s, Integer[] iArray) {
    }

    public static void staticMethod(E e, int i, String... strings) {
    }

    public static void staticMethod(int i, E e, String... strings) {
    }

    public static void staticMethod(int i1, int i2, E e, String... strings) {
    }

    public void fourParametersMethod(E e, String s, Integer[] iArray, double d) {
    }

    public void fiveParametersMethod(E e, float f, Integer[] iArray, double d, int i) {
    }

    public void intMethod(int intVar) {
    }

    public void intMethod(Integer intVar) {
    }
}