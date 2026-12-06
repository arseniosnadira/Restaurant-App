package gr.ihu.restaurant.log;
import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "audit_log")
public class AuditLog {
    @Id
    @Column(name = "log_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer log_id;

    @Column(name = "table_name", nullable = false)
    private String table_name;

    @Column(name = "action_type", nullable = false)
    private String action;

    @Column(name = "record_id")
    private Integer record_id;

    @Column(name = "changed_by", nullable = false)
    private String user;

    @Column(name = "changed_at", nullable = false)
    private Timestamp change_time;

    public AuditLog() {
    }

    public Integer getLog_id() {
        return log_id;
    }

    public Integer getRecord_id() {
        return record_id;
    }

    public String getAction() {
        return action;
    }

    public String getTable_name() {
        return table_name;
    }

    public String getUser() {
        return user;
    }

    public Timestamp getChange_time() {
        return change_time;
    }

    @Override
    public String toString() {
        return "-----AUDIT LOG DETAILS-----" +
                "\nLog id: " + log_id +
                "\nTable name: " + table_name +
                "\nAction type: " + action +
                "\nRecord id: " + record_id +
                "\nChanged by: " + user +
                "\nTime: " + change_time;
    }
}
