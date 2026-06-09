import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Main {

    public static void main(String[] args) {
        String savePath = "D:\\Games\\savegames";
        String zipFilePath = savePath + "\\archive.zip";

        
        GameProgress level1 = new GameProgress(100, 3, 1, 12.5);
        GameProgress level2 = new GameProgress(80, 2, 2, 15.0);
        GameProgress level3 = new GameProgress(50, 1, 3, 25.5);


        List<String> savedFiles = new ArrayList<>();
        savedFiles.add(saveGame(savePath + "\\save1.dat", level1));
        savedFiles.add(saveGame(savePath + "\\save2.dat", level2));
        savedFiles.add(saveGame(savePath + "\\save3.dat", level3));


        zipFiles(zipFilePath, savedFiles);


        deleteSaveFiles(savedFiles);
    }

    public static String saveGame(String path, GameProgress gameProgress) {
        try (FileOutputStream fos = new FileOutputStream(path);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(gameProgress);
            System.out.println("Сохранение игры: " + path);
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении игры: " + e.getMessage());
        }
        return path;
    }

    public static void zipFiles(String zipFilePath, List<String> srcFiles) {
        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFilePath))) {
            for (String srcFile : srcFiles) {
                try (FileInputStream fis = new FileInputStream(srcFile)) {
                    ZipEntry zipEntry = new ZipEntry(new File(srcFile).getName());
                    zos.putNextEntry(zipEntry);
                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = fis.read(buffer)) > 0) {
                        zos.write(buffer, 0, length);
                    }
                    zos.closeEntry();
                } catch (IOException e) {
                    System.err.println("Ошибка при архивировании файла " + srcFile + ": " + e.getMessage());
                }
            }
            System.out.println("Архив создан: " + zipFilePath);
        } catch (IOException e) {
            System.err.println("Ошибка при создании архива: " + e.getMessage());
        }
    }

    public static void deleteSaveFiles(List<String> files) {
        for (String filePath : files) {
            File file = new File(filePath);
            if (file.delete()) {
                System.out.println("Удален файл: " + filePath);
            } else {
                System.err.println("Ошибка при удалении файла: " + filePath);
            }
        }
    }
}
