package kr.co.mdi.device.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import kr.co.mdi.device.entity.DeviceEntity;
import kr.co.mdi.device.entity.ManfStatEntity;
import kr.co.mdi.device.service.DeviceService;

@Controller
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    // DEVICE 목록 페이지
    @GetMapping("/devices")
    public String deviceList(Model model) {
        List<DeviceEntity> deviceList = deviceService.getDeviceList();
        List<ManfStatEntity> manfStats = deviceService.getDeviceManufacturerDistribution();

        int totalDeviceCount = deviceList.size();

        model.addAttribute("devices", deviceList);
        model.addAttribute("totalDeviceCount", totalDeviceCount);
        model.addAttribute("manfStats", manfStats);

        return "device/device-list";
    }

    // DEVICE 상세 페이지
    @GetMapping("/devices/{deviceId}")
    public String deviceDetail(@PathVariable Integer deviceId, Model model) {
        DeviceEntity device = deviceService.getDeviceById(deviceId);

        if (device == null) {
            return "error/404";
        }

        model.addAttribute("device", device);
        model.addAttribute("typeDevice", device.getDeviceType() != null ? device.getDeviceType().getTypeDevice() : null);

        return "device/device-detail-current";
    }

    // DEVICE 검색 페이지
    @GetMapping("/search/device")
    public String searchDevice(@RequestParam("catgo") String catgo,
                               @RequestParam("search") String search,
                               Model model) {
        List<DeviceEntity> deviceResults;

        if ("manf_device".equals(catgo)) {
            deviceResults = deviceService.getDeviceListByManufacturer(search);

        } else if ("name_device".equals(catgo)) {
            deviceResults = deviceService.getDeviceListByName(search);

        } else if ("id_cpu_device".equals(catgo)) {
            deviceResults = deviceService.getDeviceListByCpuId(Integer.parseInt(search));

        } else if ("type_device".equals(catgo)) {
            deviceResults = deviceService.getDeviceListByType(search);

        } else if ("release_device".equals(catgo)) {
            deviceResults = deviceService.getDeviceListByReleaseYear(Integer.parseInt(search));

        } else if ("cpu_manf_device".equals(catgo)) {
            // search 파라미터를 "idCpu:manf" 형태로 넘긴다고 가정 (예: "24:HP")
            String[] parts = search.split(":");
            int idCpu = Integer.parseInt(parts[0]);
            String manf = parts[1];
            deviceResults = deviceService.getDeviceListByCpuAndManf(idCpu, manf);

        } else {
            deviceResults = List.of();
        }

        model.addAttribute("search", search);
        model.addAttribute("deviceResults", deviceResults);
        return "search/deviceResult";
    }
}
