package kr.co.mdi.base;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import kr.co.mdi.cpu.dto.CpuProjectionDto;
import kr.co.mdi.cpu.service.CpuService;
import kr.co.mdi.device.entity.DeviceEntity;
import kr.co.mdi.device.service.DeviceService;

@Controller
public class BaseController {

    private final CpuService cpuService;
    private final DeviceService deviceService;

    public BaseController(CpuService cpuService, DeviceService deviceService) {
        this.cpuService = cpuService;
        this.deviceService = deviceService;
    }

    // BASE 페이지 (CPU + DEVICE 통합)
//    @GetMapping("/base")
//    public String basePage(Model model) {
//        List<CpuEntity> cpuList = cpuService.getCpuList();
//        List<DeviceEntity> deviceList = deviceService.getDeviceList();
//
//        model.addAttribute("cpus", cpuList);
//        model.addAttribute("devices", deviceList);
//
//        return "base/base-list";
//    }
    
    @GetMapping("/base")
    public String basePage(Model model) {
        List<CpuProjectionDto> cpuList = cpuService.getCpuList()
                                                   .stream()
                                                   .map(CpuProjectionDto::new)
                                                   .toList();
        List<DeviceEntity> deviceList = deviceService.getDeviceList();

        model.addAttribute("cpus", cpuList);   // DTO 리스트
        model.addAttribute("devices", deviceList);

        return "base/base-list";
    }

    
}
