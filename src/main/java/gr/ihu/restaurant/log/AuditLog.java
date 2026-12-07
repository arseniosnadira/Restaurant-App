package gr.ihu.restaurant.log;
import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "audit_log")
public class AuditLog {
    @Id
    @Column(name = "log_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer logId;

    @Column(name = "table_name", nullable = false)
    private String tableName;

    @Column(name = "action_type", nullable = false)
    private String action;

    @Column(name = "record_id")
    private Integer recordId;

    @Column(name = "changed_by", nullable = false)
    private String user;

    @Column(name = "changed_at", nullable = false)
    private Timestamp changeTime;

    public AuditLog() {
    }

    public Integer getLogId() {
        return logId;
    }

    public Integer getRecordId() {
        return recordId;
    }

    public String getAction() {
        return action;
    }

    public String getTableName() {
        return tableName;
    }

    public String getUser() {
        return user;
    }

    public Timestamp getChangeTime() {
        return changeTime;
    }

    @Override
    public String toString() {
        return "-----AUDIT LOG DETAILS-----" +
                "\nLog id: " + logId +
                "\nTable name: " + tableName +
                "\nAction type: " + action +
                "\nRecord id: " + recordId +
                "\nChanged by: " + user +
                "\nTime: " + changeTime;
    }
}
