package Membership;

import core.Facility;
import java.time.LocalDateTime;
import java.util.List;

public interface AccessControlled {

    boolean canAccess(Facility facility);

    // 依時間判斷權限 (例如：離峰會員只能白天進場)
    boolean canAccessAt(LocalDateTime time);

    // 列出該會員可使用的所有設施
    List<Facility> getAccessibleFacilities();
}