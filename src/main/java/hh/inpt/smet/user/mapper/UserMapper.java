package hh.inpt.smet.user.mapper;

import hh.inpt.smet.user.dto.UserDTO;
import hh.inpt.smet.user.model.UserEntity;

public class UserMapper {
    
    private UserMapper() {}
    
    public static UserEntity toEntity(UserDTO.PostInput dto) {
        if (dto == null) return null;
        
        UserEntity entity = new UserEntity();
        entity.setEmail(dto.getEmail());
        entity.setFullName(dto.getFullName());
        entity.setHidden(dto.getHidden());
        return entity;
    }
    
    public static UserDTO.PostOutput toOutput(UserEntity entity) {
        if (entity == null) return null;
        
        return new UserDTO.PostOutput(
            entity.getId(),
            entity.getEmail(),
            entity.getFullName()
        );
    }
}