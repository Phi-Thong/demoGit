package poly.cafe.entity;

import java.sql.Timestamp;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class Bill {

    private Long id;
    private String username;
    private Integer cardId;
    @Builder.Default
    private Timestamp checkin = new Timestamp(System.currentTimeMillis());
    private Timestamp checkout;
    private int status;
}
