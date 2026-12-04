package com.mycompany.pp_fp11;

import java.util.Objects;

/**
 *
 * @author Utilizador
 */
public class PPod {

    
    public static final int MAX_MEMORY_KB = 100 * 1024;

   
    public static final int MAX_FILES = 20;

    
    public static final String SUPPORTED_EXTENSION = "mp3";

    
    private static int globalAddFileFailures = 0;

    private final File[] files;
    private final SortAlgorithm sortAlgorithm;
    private int fileCount;
    private int usedMemoryKB;
    private int currentIndex;

    
    public PPod(SortAlgorithm sortAlgorithm) {
        this.sortAlgorithm = Objects.requireNonNull(sortAlgorithm, "O algoritmo não pode ser null");
        this.files = new File[MAX_FILES];
        this.fileCount = 0;
        this.usedMemoryKB = 0;
        this.currentIndex = -1;
    }

    
    public void addFile(File file) throws MaxFilesException, MemoryFullException {
        try {
            doAddFile(file);
        } catch (NullPointerException | IllegalArgumentException | MaxFilesException | MemoryFullException e) {
            globalAddFileFailures++;
            throw e;
        }
    }

    private void doAddFile(File file) throws MaxFilesException, MemoryFullException {
        if (file == null) {
            throw new NullPointerException("O ficheiro é null");
        }
        if (file.getSizeKB() <= 0) {
            throw new IllegalArgumentException("Tamanho inválido: " + file.getSizeKB() + " KB");
        }
        if (fileCount == MAX_FILES) {
            throw new MaxFilesException("Máximo de " + MAX_FILES + " ficheiros atingido");
        }
        if (usedMemoryKB + file.getSizeKB() > MAX_MEMORY_KB) {
            throw new MemoryFullException("Memória cheia: faltam "
                    + (usedMemoryKB + file.getSizeKB() - MAX_MEMORY_KB) + " KB");
        }
        files[fileCount] = file;
        fileCount++;
        usedMemoryKB += file.getSizeKB();
    }

    
    public void deleteFile(int index) {
        requireFiles();
        checkIndex(index);
        usedMemoryKB -= files[index].getSizeKB();
        for (int i = index; i < fileCount - 1; i++) {
            files[i] = files[i + 1];
        }
        fileCount--;
        files[fileCount] = null;
        if (index <= currentIndex) {
            currentIndex--;
        }
    }

    
    public void playTrack(int index) throws UnsupportedFormatException {
        checkIndex(index);
        File file = files[index];
        currentIndex = index;
        if (!SUPPORTED_EXTENSION.equalsIgnoreCase(file.getExtension())) {
            throw new UnsupportedFormatException("Extensão não suportada: ." + file.getExtension());
        }
        if (file.getDuration() <= 0) {
            throw new IllegalArgumentException("Duração inválida: " + file.getDuration() + " s");
        }
        System.out.println("A reproduzir: " + file.getName() + " (" + file.getDuration() + " s)");
    }

    
    public boolean nextTrack() {
        requireFiles();
        for (int i = currentIndex + 1; i < fileCount; i++) {
            if (tryPlay(i)) {
                return true;
            }
        }
        System.out.println("Não existem mais faixas reproduzíveis à frente.");
        return false;
    }

    
    public boolean previousTrack() {
        requireFiles();
        for (int i = currentIndex - 1; i >= 0; i--) {
            if (tryPlay(i)) {
                return true;
            }
        }
        System.out.println("Não existem mais faixas reproduzíveis atrás.");
        return false;
    }

    
    public boolean shufflePlay() {
        requireFiles();
        sortAlgorithm.sort(files, fileCount);
        currentIndex = -1;
        return nextTrack();
    }

    
    public void list() {
        System.out.println("Faixas válidas:");
        for (int i = 0; i < fileCount; i++) {
            if (isPlayable(files[i])) {
                System.out.println("  [" + i + "] " + files[i].getName());
            }
        }
    }

    
    public int getFileCount() {
        return fileCount;
    }

    
    public int getUsedMemoryKB() {
        return usedMemoryKB;
    }

    
    public static int getGlobalAddFileFailures() {
        return globalAddFileFailures;
    }

    private boolean tryPlay(int index) {
        try {
            playTrack(index);
            return true;
        } catch (UnsupportedFormatException | IllegalArgumentException e) {
            System.out.println("A saltar a faixa " + index + ": " + e.getMessage());
            return false;
        }
    }

    private static boolean isPlayable(File file) {
        return SUPPORTED_EXTENSION.equalsIgnoreCase(file.getExtension()) && file.getDuration() > 0;
    }

    private void requireFiles() {
        if (fileCount == 0) {
            throw new IllegalStateException("O PPod não tem ficheiros");
        }
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= fileCount) {
            throw new IndexOutOfBoundsException("Índice inválido: " + index + " (ficheiros: " + fileCount + ")");
        }
    }
}
