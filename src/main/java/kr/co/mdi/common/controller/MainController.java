package kr.co.mdi.common.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import kr.co.mdi.cpu.entity.CpuEntity;
import kr.co.mdi.cpu.service.CpuService;
import kr.co.mdi.device.dto.DeviceDTO;
import kr.co.mdi.device.entity.DeviceEntity;
import kr.co.mdi.device.service.DeviceService;

@Controller
public class MainController {

    private final CpuService cpuService;
    private final DeviceService deviceService;

    public MainController(CpuService cpuService, DeviceService deviceService) {
        this.cpuService = cpuService;
        this.deviceService = deviceService;
    }

 // 메인 페이지
    @GetMapping("/")
    public String index(Model model) {

        int totalCpuCount = cpuService.getTotalCpuCount();
        int totalDeviceCount = deviceService.getTotalDeviceCount();
        model.addAttribute("totalCpuCount", totalCpuCount);
        model.addAttribute("totalDeviceCount", totalDeviceCount);

        List<CpuEntity> hotCpuList = cpuService.getHotCpuList();
        List<DeviceEntity> hotDeviceList = deviceService.getHotDeviceList();

        model.addAttribute("hotCpuList", hotCpuList);
        model.addAttribute("hotDeviceList", hotDeviceList);

        return "index";
    }


    // 로그인 페이지
    @GetMapping("/login")
    public String loginPage() {
        return "member/member-login";
    }

//    // BASE 페이지
//    @GetMapping("/base")
//    public String basePage() {
//        return "base/base";
//    }
}
