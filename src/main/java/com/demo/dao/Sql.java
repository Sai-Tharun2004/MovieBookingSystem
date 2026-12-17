package com.demo.dao;
import java.sql.*;
import java.util.*;

final class Sql {
    private Sql(){}
    static PreparedStatement prepare(Connection c,String sql,Object... params) throws SQLException {
        PreparedStatement p=c.prepareStatement(sql);
        try { for(int i=0;i<params.length;i++) p.setObject(i+1,params[i]); return p; }
        catch(SQLException e){ p.close(); throw e; }
    }
    static List<Map<String,Object>> rows(Connection c,String query,Object... params) throws SQLException {
        try(PreparedStatement p=prepare(c,query,params); ResultSet rs=p.executeQuery()){
            List<Map<String,Object>> rows=new ArrayList<>(); ResultSetMetaData meta=rs.getMetaData();
            while(rs.next()){
                Map<String,Object> row=new LinkedHashMap<>();
                for(int i=1;i<=meta.getColumnCount();i++) {
                    String key=meta.getColumnLabel(i);
                    if(Set.of("active","movie_active","theater_active","upcoming","cancellable","reviewable","ended").contains(key))
                        row.put(key,rs.getBoolean(i));
                    else {
                        Object value=rs.getObject(i);
                        if(value instanceof java.time.LocalDateTime) value=((java.time.LocalDateTime)value).format(java.time.format.DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm",Locale.ENGLISH));
                        else if(value instanceof Timestamp) value=((Timestamp)value).toLocalDateTime().format(java.time.format.DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm",Locale.ENGLISH));
                        row.put(key,value);
                    }
                }
                rows.add(row);
            }
            return rows;
        }
    }
    static Map<String,Object> one(Connection c,String query,Object... params) throws SQLException {
        List<Map<String,Object>> rows=rows(c,query,params);
        return rows.isEmpty()?null:rows.get(0);
    }
    static int update(Connection c,String query,Object... params) throws SQLException {
        try(PreparedStatement p=prepare(c,query,params)){ return p.executeUpdate(); }
    }
    static boolean truth(Object value) {
        return Boolean.TRUE.equals(value) || (value instanceof Number && ((Number)value).intValue()!=0);
    }
    static int integer(Map<String,Object> row,String key){return ((Number)row.get(key)).intValue();}
}
