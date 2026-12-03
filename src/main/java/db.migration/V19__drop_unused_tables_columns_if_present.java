package db.migration;

import org.flywaydb.core.api.migration.BaseJavaMigration;
import org.flywaydb.core.api.migration.Context;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.SingleConnectionDataSource;

import java.util.List;

/**
 * Repeats V17 for databases where version 17 was the 8.0.2 nullable fix. Written in Java, because MySQL does not
 * support DROP COLUMN IF EXISTS.
 */
public class V19__drop_unused_tables_columns_if_present extends BaseJavaMigration {

    private final List<String> obsoleteColumns = List.of(
            "authenticating_authority",
            "user_identifier",
            "user_display_name",
            "revision_parent_id",
            "revision_nbr",
            "latest_revision");

    public void migrate(Context context) {
        JdbcTemplate jdbcTemplate =
                new JdbcTemplate(new SingleConnectionDataSource(context.getConnection(), true));
        jdbcTemplate.execute("DROP TABLE IF EXISTS pdp_migrated_policies");
        jdbcTemplate.execute("DROP TABLE IF EXISTS pdp_policy_violations");

        //The index must be removed before the columns it covers
        if (exists(jdbcTemplate, "statistics", "index_name", "pdp_policy_name_revision_unique")) {
            jdbcTemplate.execute("ALTER TABLE pdp_policies DROP INDEX pdp_policy_name_revision_unique");
        }
        obsoleteColumns.stream()
                .filter(column -> exists(jdbcTemplate, "columns", "column_name", column))
                .forEach(column -> jdbcTemplate.execute("ALTER TABLE pdp_policies DROP COLUMN " + column));
    }

    private boolean exists(JdbcTemplate jdbcTemplate, String schemaTable, String nameColumn, String name) {
        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM information_schema." + schemaTable +
                        " WHERE table_schema = DATABASE() AND table_name = 'pdp_policies' AND " + nameColumn + " = ?",
                Integer.class, name);
        return count != null && count > 0;
    }
}
