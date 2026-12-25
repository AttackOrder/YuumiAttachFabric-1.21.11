package com.yuumizoomi.yuumiattach;

import java.util.UUID;

public interface IYuumiProxy {
    UUID getHostPlayer();
    void setHostPlayer(UUID uuid);
    
    UUID getRiderPlayer();
    void setRiderPlayer(UUID uuid);

    UUID getBookUuid();
    void setBookUuid(UUID uuid);
}
