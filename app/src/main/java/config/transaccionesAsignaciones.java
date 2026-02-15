package config;

public class transaccionesAsignaciones {

    //DB NAME
    public static final String dbName = "gestionHerramientas";

    public static final int version = 1;
    //table
    public static final String Asignaciones = "Asignaciones";
    //tb persons field
    public static final  String id = "id";
    public static final  String herramienta_id = "herramienta_id";
    public static final  String tecnico_id = "tecnico_id" ;
    public static final  String fecha_inicio = "fecha_fin";
    public static final  String fecha_fin = "fecha_fin";
    public static final  String fecha_devolucion = "fecha_devolucion";
    public static  final  String notas_entrega = "notas_entrega";
    public static  final  String foto_entrega_uri  = "foto_entrega_uri ";

    public static final String createTableAssignments = "CREATE TABLE IF NOT EXISTS " + Asignaciones + " ( " +

            id + " TEXT PRIMARY KEY, " +
            herramienta_id + " TEXT NOT NULL, " +
            tecnico_id + " INTEGER NOT NULL, " +
            fecha_inicio + " TEXT NOT NULL, " +
            fecha_fin + " TEXT NOT NULL, " +
            fecha_devolucion + " TEXT, " +
            notas_entrega +" TEXT, "+
            foto_entrega_uri + " TEXT NOT NULL," +
            " FOREIGN KEY(herramienta_id) REFERENCES Herramientas(SerialNumber)," +
            " FOREING KEY(tecnico_id) REFERENCES Tecnicos(id);";


    //DDL DROP
    public static final String dropTableTools = "DROP TABLE IF Exist   " + Asignaciones;

    public static final String selectTableTools = " SELECT * FROM " + Asignaciones;
}
