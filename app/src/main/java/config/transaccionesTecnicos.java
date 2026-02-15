package config;

public class transaccionesTecnicos {

    //DB NAME
    public static final String dbName = "gestionHerramientas";

    public static final int version = 1;
    //table
    public static final String Tecnicos = "Tecnicos";
    //tb persons field
    public static final  String id = "id";
    public static final  String nombre = "nombre";
    public static final  String telefono = "telefono";
    public static final  String especialidad = "especialidad" ;


    public static final String createTableTechnicians = "CREATE TABLE IF NOT EXISTS " + Tecnicos + " ( " +

            id + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            nombre + " TEXT NOT NULL, " +
            telefono + " TEXT, " +
            especialidad + " TEXT);";

    //DDL DROP
    public static final String dropTableTools = "DROP TABLE IF Exist   " + Tecnicos;

    public static final String selectTableTools = " SELECT * FROM " + Tecnicos;

}
