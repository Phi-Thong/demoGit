package poly.cafe.dao;

import java.util.Date;
import java.util.List;
import poly.cafe.entity.Revenue;

public interface RevenueDAO {
    List<Revenue.ByCategory> getByCategory(Date begin, Date end);
    List<Revenue.ByUser> getByUser(Date begin, Date end);
}
