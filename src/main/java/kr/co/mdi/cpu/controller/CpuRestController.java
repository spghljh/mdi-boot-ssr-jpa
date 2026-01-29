package kr.co.mdi.cpu.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import kr.co.mdi.cpu.entity.CpuEntity;
import kr.co.mdi.cpu.service.CpuService;

@RestController
@RequestMapping("/api/cpus")
public class CpuRestController {

    private final CpuService cpuService;

    public CpuRestController(CpuService cpuService) {
        this.cpuService = cpuService;
    }

    @GetMapping
    public List<CpuEntity> getCpuList() {
        return cpuService.getCpuList();
    }
}
