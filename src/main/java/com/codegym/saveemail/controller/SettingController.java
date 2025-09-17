package com.codegym.saveemail.controller;

import com.codegym.saveemail.model.Setting;
import com.codegym.saveemail.model.SettingForm;
import com.codegym.saveemail.service.ISettingService;
import com.codegym.saveemail.service.SettingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/setting")
public class SettingController {

    @Autowired
    private SettingService settingService;

    @Value("${file-upload}")
    private String fileUpload;

    @GetMapping("")
    public String index(Model model) {
        List<Setting> settings = settingService.findAll();
        model.addAttribute("settings", settings);
        return "/index";
    }

    @GetMapping("/create")
    public ModelAndView showCreateForm() {
        ModelAndView modelAndView = new ModelAndView("/setting"); // gọi create.html
        modelAndView.addObject("settingForm", new SettingForm());
        return modelAndView;
    }

    @PostMapping("/save")
    public ModelAndView saveSetting(@ModelAttribute SettingForm settingForm) {
        MultipartFile multipartFile = settingForm.getFile();
        String fileName = multipartFile.getOriginalFilename();
        try {
            FileCopyUtils.copy(settingForm.getFile().getBytes(), new File(fileUpload + fileName));
        } catch (IOException ex) {
            ex.printStackTrace();
        }

        Setting setting = new Setting(settingForm.getId(), settingForm.getLanguages(), settingForm.getPageSize(), settingForm.isSpamFilter(), fileName);
        settingService.save(setting);

        // Redirect to index page after saving
        return new ModelAndView("redirect:/setting");
    }
}
