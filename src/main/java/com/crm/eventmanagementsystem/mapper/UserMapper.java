package com.crm.eventmanagementsystem.mapper;
import com.crm.eventmanagementsystem.model.User;
import com.crm.eventmanagementsystem.dto.response.UserResponseDTO;


//“Mapper layer avoids duplication and keeps controllers clean.”
public class UserMapper {
    public static UserResponseDTO toDto(User user) {
    UserResponseDTO dto = new UserResponseDTO();
    dto.setId(user.getId());
    dto.setEmail(user.getEmail());
    dto.setRole(user.getRole());
    return dto;
   }

}
