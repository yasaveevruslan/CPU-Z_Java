package RoboSimJava;

import oshi.SystemInfo;
import oshi.hardware.*;
import oshi.software.os.OperatingSystem;
import oshi.util.FormatUtil;

public class Main {
    public static void main(String[] args) {
        SystemInfo systemInfo = new SystemInfo();
        HardwareAbstractionLayer hardware = systemInfo.getHardware();
        OperatingSystem os = systemInfo.getOperatingSystem();

        // 1. Информация о процессоре (CPU)
        CentralProcessor processor = hardware.getProcessor();
        System.out.println("=== ПРОЦЕССОР ===");
        System.out.println("Название: " + processor.getProcessorIdentifier().getName());
        System.out.println("Вендор: " + processor.getProcessorIdentifier().getVendor());
        System.out.println("Ядер (физических): " + processor.getPhysicalProcessorCount());
        System.out.println("Потоков (логических): " + processor.getLogicalProcessorCount());
        // Максимальная частота
        long maxFreq = processor.getMaxFreq();
        System.out.println("Макс. частота: " + (maxFreq > 0 ? maxFreq / 1_000_000_000 + " GHz" : "N/A"));

        // 2. Информация об оперативной памяти (RAM)
        GlobalMemory memory = hardware.getMemory();
        System.out.println("\n=== ПАМЯТЬ ===");
        System.out.println("Всего: " + FormatUtil.formatBytes(memory.getTotal()));
        System.out.println("Доступно: " + FormatUtil.formatBytes(memory.getAvailable()));

        // 3. Информация о материнской плате
        ComputerSystem computerSystem = hardware.getComputerSystem();
        System.out.println("\n=== МАТЕРИНСКАЯ ПЛАТА ===");
        System.out.println("Производитель: " + computerSystem.getManufacturer());
        System.out.println("Модель: " + computerSystem.getModel());
        System.out.println("Версия BIOS: " + computerSystem.getFirmware().getVersion());
        System.out.println("Серийный номер: " + computerSystem.getSerialNumber());

        // 4. Информация об ОС
        System.out.println("\n=== ОПЕРАЦИОННАЯ СИСТЕМА ===");
        System.out.println("Название: " + os.getFamily());
        System.out.println("Версия: " + os.getVersionInfo().getVersion());
    }
}