package com.codegym.saveemail.service;

import com.codegym.saveemail.model.Setting;

import java.util.List;

public interface ISettingService {
    List<Setting> findAll();

    void save(Setting setting);

    Setting findById(int id);

    void update(int id, Setting setting);

    void remove(int id);
}
