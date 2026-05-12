package es.uniovi.reflection.met_50.compliant;

import java.util.HashMap;
import java.util.Map;

public class MET_50_CMU_Examples_OverloadedMethods_Compliant extends HashMap<Integer,Integer>{
    HashMap<Integer,Integer> hm;
    public MET_50_CMU_Examples_OverloadedMethods_Compliant() {
        hm = new HashMap<Integer, Integer>();
        // SSN records
        hm.put(1, 111990000);
        hm.put(2, 222990000);
        hm.put(3, 333990000);
    }
    public String getDataByValue(Integer i) {
        // No longer overloaded
        String s = get(i).toString(); // Get a particular record
        return (s.substring(0, 3) + "-" + s.substring(3, 5) + "-" +
                s.substring(5, 9));

    }
    public Integer getDataByIndex(int i) {
        // No longer overloaded
        return hm.get(i); // Get record at position 'i'
    }
    // Checks whether the ssn exists
    @Override public Integer get(Object data) {
        // SecurityManagerCheck()

        for (Map.Entry<Integer, Integer> entry : hm.entrySet()) {
            if(entry.getValue().equals(data)) {
                return entry.getValue();  // Exists
            }
        }
        return null;
    }
    public static void main(String[] args) {
        MET_50_CMU_Examples_OverloadedMethods_Compliant bo = new MET_50_CMU_Examples_OverloadedMethods_Compliant();
        // Get record at index '3'
        System.out.println(bo.getDataByIndex(3));
        //Get record containing data '111990000'
        System.out.println(bo.getDataByValue((Integer)111990000));
    }
}