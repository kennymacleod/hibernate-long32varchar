package reproduce;

import org.hibernate.annotations.JdbcTypeCode;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import static org.hibernate.type.SqlTypes.CLOB;
import static org.hibernate.type.SqlTypes.LONG32VARCHAR;
import static org.hibernate.type.SqlTypes.LONGVARCHAR;

@Entity
public class MyEntity {
    @Id
    @GeneratedValue
    private long id;

    @JdbcTypeCode(LONGVARCHAR)
    private String longStr;

    @JdbcTypeCode(LONG32VARCHAR)
    private String long32Str;

    @JdbcTypeCode(CLOB)
    private String clob;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getLongStr() {
        return longStr;
    }

    public void setLongStr(String longValue) {
        this.longStr = longValue;
    }

    public String getLong32Str() {
        return long32Str;
    }

    public void setLong32Str(String long32Value) {
        this.long32Str = long32Value;
    }

    public String getClob() {
        return clob;
    }

    public void setClob(String clob) {
        this.clob = clob;
    }
}
