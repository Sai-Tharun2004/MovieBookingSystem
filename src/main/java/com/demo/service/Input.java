package com.demo.service;
import com.demo.exceptions.BookingException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public final class Input {
    private Input(){}
    public static String text(String v,int max,String label){
        if(v==null || v.trim().isEmpty() || v.trim().length()>max) throw new BookingException(label+" is required (max "+max+" characters).");
        return v.trim();
    }
    public static int number(String v,int min,int max,String label){
        try { int n=Integer.parseInt(v); if(n>=min && n<=max) return n; } catch(Exception ignored){}
        throw new BookingException(label+" must be between "+min+" and "+max+".");
    }
    public static int id(String v){ return number(v,1,Integer.MAX_VALUE,"ID"); }
    public static BigDecimal price(String v){
        try { BigDecimal p=new BigDecimal(v); if(p.scale()<=2 && p.signum()>0 && p.compareTo(new BigDecimal("99999"))<=0) return p; } catch(Exception ignored){}
        throw new BookingException("Enter a positive price up to ₹99,999 (two decimal places).");
    }
    public static LocalDateTime date(String v){
        try { return LocalDateTime.parse(v); } catch(Exception e){ throw new BookingException("Choose a valid date and time."); }
    }
}
