package kr.co.mdi.cpu.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import kr.co.mdi.cpu.entity.CoreStatEntity;
import kr.co.mdi.cpu.entity.CpuEntity;
import kr.co.mdi.cpu.service.CpuService;
import kr.co.mdi.device.entity.DeviceEntity;
import kr.co.mdi.device.entity.ManfStatEntity;
import kr.co.mdi.device.service.DeviceService;

@Controller
public class CpuController {

    private final CpuService cpuService;
    private final DeviceService deviceService;

    public CpuController(CpuService cpuService, DeviceService deviceService) {
        this.cpuService = cpuService;
        this.deviceService = deviceService;
    }

    // CPU 목록 페이지
    @GetMapping("/cpus")
    public String cpuList(Model model) {
        List<CpuEntity> cpuList = cpuService.getCpuList();
        List<CoreStatEntity> coreStats = cpuService.getCoreCpuDistribution();

        int totalCpuCount = cpuList.size();

        model.addAttribute("cpus", cpuList);
        model.addAttribute("totalCpuCount", totalCpuCount);
        model.addAttribute("coreStats", coreStats);

        return "cpu/cpu-list";
    }

    // CPU 상세 페이지
    @GetMapping("/cpus/{cpuId}")
    public String cpuDetail(@PathVariable Integer cpuId, Model model) {
        CpuEntity cpu = cpuService.getCpuById(cpuId);
        if (cpu == null) {
            return "error/404";
        }

        String cpuName = cpu.getNameCpu();
        List<DeviceEntity> devices = deviceService.getDevicesByCpuName(cpuName);
        List<ManfStatEntity> brandCounts = deviceService.getDeviceManufacturerDistribution();

        model.addAttribute("cpu", cpu);
        model.addAttribute("devices", devices);
        model.addAttribute("brandCounts", brandCounts);

        return "cpu/cpu-detail-current";
    }

    // CPU 코어 그래프 페이지
    @GetMapping("/cpu-core-graph/{name}")
    public String cpuCoreGraph(@PathVariable String name, Model model) {
        CpuEntity cpu = cpuService.getCpuByName(name);
        if (cpu == null) {
            return "error/404";
        }

        model.addAttribute("coreCpu", cpu.getCoreCpu());
        model.addAttribute("nameCpu", cpu.getNameCpu());
        return "cpu/core-graph";
    }

    // CPU 검색 페이지
    @GetMapping("/search/cpu")
    public String searchCpu(@RequestParam("catgo") String catgo,
                            @RequestParam("search") String search,
                            Model model) {
        List<CpuEntity> cpuResults;

        switch (catgo) {
            case "name_cpu":
                cpuResults = cpuService.getCpuListByName(search);
                break;
            case "manf_cpu":
                // 제조사 코드 기준 검색
                cpuResults = cpuService.getCpuListByManufacturerCode(search);
                break;
            case "type_cpu":
                // CPU 타입 코드 기준 검색
                cpuResults = cpuService.getCpuListByTypeCode(search);
                break;
            case "core_cpu":
                cpuResults = cpuService.getCpuListByCore(Integer.parseInt(search));
                break;
            case "thread_cpu":
                cpuResults = cpuService.getCpuListByThread(Integer.parseInt(search));
                break;
            case "release_cpu":
                cpuResults = cpuService.getCpuListByRelease(Integer.parseInt(search));
                break;
            default:
                cpuResults = List.of();
        }

        model.addAttribute("search", search);
        model.addAttribute("cpuResults", cpuResults);
        return "search/cpuResult";
    }
}
