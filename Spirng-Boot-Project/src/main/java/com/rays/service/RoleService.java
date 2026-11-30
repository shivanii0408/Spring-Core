
package com.rays.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.rays.dao.RoleDAO;
import com.rays.dto.RoleDTO;

@Service
@Transactional
public class RoleService {

    @Autowired
    private RoleDAO dao;

    @Transactional(propagation = Propagation.REQUIRED)
    public long add(RoleDTO dto) {

        RoleDTO existDto = findByName(dto.getName());

        if (existDto != null) {
            throw new RuntimeException("role name is already exist");
        }

        return dao.add(dto);
    }

    @Transactional(propagation = Propagation.REQUIRED)
    public void update(RoleDTO dto) {

        RoleDTO existDto = findByName(dto.getName());

        if (existDto != null && !existDto.getId().equals(dto.getId())) {
            throw new RuntimeException("role name is already exist");
        }

        dao.update(dto);
    }

    @Transactional(propagation = Propagation.REQUIRED)
    public long save(RoleDTO dto) {

        if (dto.getId() != null && dto.getId() > 0) {
            dao.update(dto);
        } else {
            dao.add(dto);
        }

        return dto.getId();
    }

    @Transactional(propagation = Propagation.REQUIRED)
    public void delete(long id) {
        dao.delete(id);
    }

    @Transactional(readOnly = true)
    public RoleDTO findByPk(long id) {
        return dao.findByPk(id);
    }

    @Transactional(readOnly = true)
    public RoleDTO findByName(String name) {
        return dao.findByUniqueKey("name", name);
    }

    @Transactional(readOnly = true)
    public List<RoleDTO> list() {
        return dao.list();
    }
}
