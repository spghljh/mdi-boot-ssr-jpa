package kr.co.mdi.base;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import kr.co.mdi.cpu.service.CpuService;
import kr.co.mdi.device.service.DeviceService;

@Controller
public class BaseController {

    private final CpuService cpuService;
    private final DeviceService deviceService;

    // 생성자 주입
    public BaseController(CpuService cpuService, DeviceService deviceService) {
        this.cpuService = cpuService;
        this.deviceService = deviceService;
    }

    // BASE 페이지 (CPU + DEVICE 통합)
    @GetMapping("/base")
    public String basePage(Model model) {
        model.addAttribute("cpus", cpuService.getCpuList());     // List<CpuEntity>
        model.addAttribute("devices", deviceService.getDeviceList()); // List<DeviceEntity>
        return "base/base-list";
    }
}
