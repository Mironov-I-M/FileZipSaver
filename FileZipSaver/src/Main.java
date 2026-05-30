import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Main {

    public static void main(String[] args) {

        String saveDir = "C:\\Java Projects\\Games\\savegames";
        String zipPath = saveDir + "\\zip.zip";

        GameProgress game1 = new GameProgress(100, 5, 2, 120.5);
        GameProgress game2 = new GameProgress(85, 3, 4, 250.0);
        GameProgress game3 = new GameProgress(60, 7, 6, 450.75);

        File directory = new File(saveDir);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        saveGame(saveDir + "\\save1.dat", game1);
        saveGame(saveDir + "\\save2.dat", game2);
        saveGame(saveDir + "\\save3.dat", game3);

        String[] filesToZip = {
                saveDir + "\\save1.dat",
                saveDir + "\\save2.dat",
                saveDir + "\\save3.dat"
        };

        zipFiles(zipPath, filesToZip);

        for (String filePath : filesToZip) {
            File file = new File(filePath);
            if (file.exists() && file.isFile()) {
                file.delete();
                System.out.println("Удален файл: " + filePath);
            }
        }

        System.out.println("Операция завершена!");
    }

    public static void saveGame(String filePath, GameProgress game) {
        try (FileOutputStream fos = new FileOutputStream(filePath);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(game);
            System.out.println("Сохранение создано: " + filePath);
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении игры: " + e.getMessage());
        }
    }

    public static void zipFiles(String zipFilePath, String[] filesToZip) {
        try (FileOutputStream fos = new FileOutputStream(zipFilePath);
             ZipOutputStream zos = new ZipOutputStream(fos)) {

            for (String filePath : filesToZip) {
                File file = new File(filePath);
                if (!file.exists()) {
                    System.err.println("Файл не найден, пропускаем: " + filePath);
                    continue;
                }

                try (FileInputStream fis = new FileInputStream(file)) {
                    ZipEntry entry = new ZipEntry(file.getName());
                    zos.putNextEntry(entry);
                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = fis.read(buffer)) > 0) {
                        zos.write(buffer, 0, length);
                    }

                    zos.closeEntry();
                    System.out.println("Добавлен в архив: " + filePath);
                } catch (IOException e) {
                    System.err.println("Ошибка при чтении файла для архивации: " + filePath + " -> " + e.getMessage());
                }
            }
            System.out.println("Архив успешно создан: " + zipFilePath);
        } catch (IOException e) {
            System.err.println("Ошибка при создании архива: " + e.getMessage());
        }
    }
}