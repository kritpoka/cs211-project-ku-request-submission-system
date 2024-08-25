package ku.cs.services;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public abstract class Datasource<T> {
    private final String directoryName;
    private final String fileName;

    public Datasource(String directoryName, String fileName) {
        this.directoryName = directoryName;
        this.fileName = fileName;

        this.checkFileIsExisted();
    }

    private void checkFileIsExisted() {
        File file = new File(directoryName);

        if (!file.exists())
            file.mkdirs();

        String filePath = directoryName + File.separator + fileName;

        file = new File(filePath);

        if (!file.exists())
            try {
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
    }

    public BufferedReader readBuffer() {
        File file = new File(directoryName + File.separator + fileName);

        FileInputStream fileInputStream = null;

        try {
            fileInputStream = new FileInputStream(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        InputStreamReader inputStreamReader = new InputStreamReader(
                fileInputStream,
                StandardCharsets.UTF_8
        );

        return new BufferedReader(inputStreamReader);
    }

    public BufferedWriter writeBuffer() {
        File file = new File(directoryName + File.separator + fileName);

        FileOutputStream fileOutputStream = null;

        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(
                fileOutputStream,
                StandardCharsets.UTF_8
        );

        return new BufferedWriter(outputStreamWriter);
    }

    public abstract ArrayList<T> read();
    public abstract void write(ArrayList<T> data);
}
