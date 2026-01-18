package poly.cafe.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class BillDetail {

    private Long id;
    private Long billId;
    private String drinkId;
    private Double unitPrice;
    private Double discount;
    private Integer quantity;
    private String drinkName;

    public String getDrinkName() {
        return drinkName;
    }

    public double getAmount() {
        return unitPrice * quantity * (1 - discount);
    }
}
