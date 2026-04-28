package com.example.swoosh.dto.room;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RoomRequestDTO {
    private Long userId;
    private String roomName;
    private String roomDescription;
    private Integer maxReceivers;
}
