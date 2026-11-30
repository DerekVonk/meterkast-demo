package nl.pancompany.meterkast.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class MeterSearchRepository {

    private final JdbcTemplate jdbcTemplate;

    public MeterSearchRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Map<String, Object>> findByPostcode(String postcode) {
        String sql = "SELECT ean, street, house_number, postcode, city FROM meter WHERE postcode = '" + postcode + "' ORDER BY ean";
        return jdbcTemplate.queryForList(sql);
    }
}
