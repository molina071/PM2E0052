package config;

public class transaccionesHerramientas {

    //DB NAME
    public static final String dbName = "gestionHerramientas";

    public static final int version = 1;
    //table
    public static final String Herramientas = "Herramientas";
    //tb persons field
    public static final  String serialNumber = "serialNumber";
    public static final  String nombre = "nombre";
    public static final  String descripcion = "descripcion";
    public static final  String especificaciones = "especificaciones" ;
    public static final  String foto = "foto";
    public static  final  String estado = "estado";

    public static final String createTableTools = "CREATE TABLE IF NOT EXISTS " + Herramientas + " ( " +

            serialNumber + " TEXT PRIMARY KEY, " +
            nombre + " TEXT NOT NULL, " +
            descripcion + " TEXT NOT NULL, " +
            especificaciones + " TEXT NOT NULL, " +
            foto + " TEXT " +
            estado +" TEXT NOT NULL DEFAULT '1');";

    //DDL DROP
    public static final String dropTableTools = "DROP TABLE IF Exist   " + Herramientas;

    public static final String selectTableTools = " SELECT * FROM " + Herramientas;

}
