package util;

import org.sql2o.Sql2o;

/**
 *
 * @author Daniel
 * Singleton que obtiene el nexo con la BD
 */
public class Sql2oDAO {
    protected static Sql2o sql2o;

    public static Sql2o getSql2o() {
        if (sql2o == null) {
            sql2o = new Sql2o("jdbc:mysql://localhost:3306/netflix", "root", "goku2010.");
        }
        return sql2o;
    }

}