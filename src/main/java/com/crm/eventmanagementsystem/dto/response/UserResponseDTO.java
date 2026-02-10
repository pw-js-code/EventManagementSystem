package com.crm.eventmanagementsystem.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder    //password never sent to client
public class UserResponseDTO {
    private Long id;
    private String email;
    private String role;
}
