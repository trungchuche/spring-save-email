package com.codegym.saveemail.service;

import com.codegym.saveemail.model.Setting;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SettingService implements ISettingService {
    private final List<Setting> settings;

    public SettingService() {
        settings = new ArrayList<>();
    }


    @Override
    public List<Setting> findAll() {
        return settings;
    }

    @Override
    public void save(Setting setting) {
        settings.add(setting);
    }

    @Override
    public Setting findById(int id) {
        return settings.get(id);
    }

    @Override
    public void update(int id, Setting setting) {
        int index = settings.indexOf(findById(id));
        settings.set(index, setting);
    }

    @Override
    public void remove(int id) {
        settings.remove(findById(id));
    }
}
