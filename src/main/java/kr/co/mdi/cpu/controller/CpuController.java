package kr.co.mdi.cpu.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import kr.co.mdi.cpu.dto.CoreStatDTO;
import kr.co.mdi.cpu.entity.CpuEntity;
import kr.co.mdi.cpu.service.CpuService;
import kr.co.mdi.device.dto.BrandCountDTO;
import kr.co.mdi.device.entity.DeviceEntity;
import kr.co.mdi.device.service.DeviceService;

@Controller
public class CpuController {

    private final CpuService cpuService;
    private final DeviceService deviceService;

    public CpuController(CpuService cpuService, DeviceService deviceService) {
        this.cpuService = cpuService;
        this.deviceService = deviceService;
    }

    /** 전체 프로세서 목록 + 통계 */
    @GetMapping("/cpus")
    public String cpuList(Model model) {
        List<CpuEntity> cpuList = cpuService.getCpuList();
        List<CoreStatDTO> coreStats = cpuService.getCoreCpuDistribution();

        int totalCpuCount = cpuList.size();

        model.addAttribute("cpus", cpuList);
        model.addAttribute("totalCpuCount", totalCpuCount);
        model.addAttribute("coreStats", coreStats);

        return "cpu/cpu-list";
    }

    /** 단일 프로세서 상세 */
    @GetMapping("/cpus/{cpuId}")
    public String cpuDetail(@PathVariable Integer cpuId, Model model) {
        CpuEntity cpu = cpuService.getCpuById(cpuId);
        if (cpu == null) {
            return "error/404";
        }

        String cpuName = cpu.getNameCpu();
        List<DeviceEntity> devices = deviceService.getDevicesByCpuName(cpuName);
        List<BrandCountDTO> brandCounts = deviceService.getDeviceCountByBrand(cpuName);

        model.addAttribute("cpu", cpu);
        model.addAttribute("devices", devices);
        model.addAttribute("brandCounts", brandCounts);

        return "cpu/cpu-detail-current";
    }



    /** JS Fetch 기반 CSR */
    @GetMapping("/cpus-fetch")
    public String cpuRestPageFetch() {
        return "cpu/cpu-list-fetch";
    }

    /** jQuery AJAX 기반 CSR */
    @GetMapping("/cpus-jquery")
    public String cpuRestPageJquery() {
        return "cpu/cpu-list-jquery";
    }

    /** CPU 코어 그래프 */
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

    /** CPU 검색 */
    @GetMapping("/search/cpu")
    public String searchCpu(@RequestParam("catgo") String catgo,
                            @RequestParam("search") String search,
                            Model model) {
        List<CpuEntity> cpuResults;

        if ("name_cpu".equals(catgo)) {
            cpuResults = cpuService.getCpuListByName(search);
        } else if ("manf_cpu".equals(catgo)) {
            cpuResults = cpuService.getCpuListByManufacturer(search);
        } else if ("core_cpu".equals(catgo)) {
            cpuResults = cpuService.getCpuListByCore(Integer.parseInt(search));
        } else if ("thread_cpu".equals(catgo)) {
            cpuResults = cpuService.getCpuListByThread(Integer.parseInt(search));
        } else if ("release_cpu".equals(catgo)) {
            cpuResults = cpuService.getCpuListByRelease(Integer.parseInt(search));
        } else {
            cpuResults = List.of();
        }

        model.addAttribute("search", search);
        model.addAttribute("cpuResults", cpuResults);
        return "search/cpuResult";
    }
}
