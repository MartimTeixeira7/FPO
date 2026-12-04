package com.mycompany.pp_fp11;

/**
 *
 * @author Utilizador
 */
public class PPodDemo {

    
    public static void run() {
        demoAddFile();
        demoPlayTrack();
        demoNextPrevious();
        demoDelete();
        demoShuffle();
        demoGlobalFailures();
    }

    private static void demoAddFile() {
        section("addFile");
        PPod pod = new PPod(new NameSort());
        tryAdd(pod, new File("Zebra", "mp3", 4000, 210));
        tryAdd(pod, null);
        tryAdd(pod, new File("SemTamanho", "mp3", 0, 100));
        tryAdd(pod, new File("TamanhoNegativo", "mp3", -5, 100));
        tryAdd(pod, new File("Gigante", "mp3", 100000, 100));
        try {
            tryAdd(pod, new File(null, "mp3", 100, 100));
        } catch (NullPointerException e) {
            error(e);
        }

        PPod full = new PPod(new NameSort());
        for (int i = 1; i <= PPod.MAX_FILES; i++) {
            tryAdd(full, new File("Faixa" + i, "mp3", 100, 60));
        }
        tryAdd(full, new File("Faixa21", "mp3", 100, 60));
        System.out.println("Ficheiros no player cheio: " + full.getFileCount());
    }

    private static void demoPlayTrack() {
        section("playTrack");
        PPod pod = buildPod(new NameSort());
        tryPlay(pod, 0);
        tryPlay(pod, -1);
        tryPlay(pod, 50);
        tryPlay(pod, 4);
        tryPlay(pod, 5);
    }

    private static void demoNextPrevious() {
        section("nextTrack / previousTrack");
        PPod pod = buildPod(new NameSort());
        tryPlay(pod, 3);
        tryNext(pod);
        tryNext(pod);
        tryNext(pod);
        tryPrevious(pod);
        tryPrevious(pod);
        tryPrevious(pod);
        tryPrevious(pod);
        tryPrevious(pod);
        System.out.println("Em player vazio:");
        tryNext(new PPod(new NameSort()));
        tryPrevious(new PPod(new NameSort()));
    }

    private static void demoDelete() {
        section("deleteFile / list");
        PPod empty = new PPod(new NameSort());
        tryDelete(empty, 0);

        PPod pod = buildPod(new NameSort());
        pod.list();
        tryDelete(pod, -1);
        tryDelete(pod, 99);
        tryDelete(pod, 4);
        System.out.println("Ficheiros: " + pod.getFileCount() + ", memória: " + pod.getUsedMemoryKB() + " KB");
        pod.list();
    }

    private static void demoShuffle() {
        section("shufflePlay com vários algoritmos");
        SortAlgorithm[] algorithms = {new NameSort(), new SizeSort(), new DurationSort()};
        String[] names = {"nome (asc)", "tamanho (desc)", "duração (asc)"};
        for (int i = 0; i < algorithms.length; i++) {
            System.out.println("--- Ordenação por " + names[i]);
            PPod pod = buildPod(algorithms[i]);
            try {
                pod.shufflePlay();
            } catch (IllegalStateException e) {
                error(e);
            }
            pod.list();
        }
        System.out.println("--- shufflePlay num player vazio");
        try {
            new PPod(new NameSort()).shufflePlay();
        } catch (IllegalStateException e) {
            error(e);
        }
        System.out.println("--- Algoritmo null");
        try {
            new PPod(null);
        } catch (NullPointerException e) {
            error(e);
        }
    }

    private static void demoGlobalFailures() {
        section("Falhas globais de addFile");
        System.out.println("Total de falhas: " + PPod.getGlobalAddFileFailures());
    }

    /** Cria um player com um conjunto fixo de ficheiros (válidos e inválidos). */
    private static PPod buildPod(SortAlgorithm algorithm) {
        File[] sample = {
            new File("Zebra", "mp3", 4000, 210),
            new File("Alpha", "mp3", 2500, 180),
            new File("Charlie", "mp3", 1000, 300),
            new File("Delta", "mp3", 3500, 90),
            new File("Mike", "wav", 5000, 120),
            new File("Broken", "mp3", 3000, 0)
        };
        PPod pod = new PPod(algorithm);
        for (int i = 0; i < sample.length; i++) {
            tryAdd(pod, sample[i]);
        }
        return pod;
    }

    private static void tryAdd(PPod pod, File file) {
        try {
            pod.addFile(file);
            System.out.println("Adicionado: " + file);
        } catch (MaxFilesException | MemoryFullException | NullPointerException | IllegalArgumentException e) {
            error(e);
        }
    }

    private static void tryPlay(PPod pod, int index) {
        try {
            pod.playTrack(index);
        } catch (UnsupportedFormatException | IndexOutOfBoundsException | IllegalArgumentException e) {
            error(e);
        }
    }

    private static void tryNext(PPod pod) {
        try {
            pod.nextTrack();
        } catch (IllegalStateException e) {
            error(e);
        }
    }

    private static void tryPrevious(PPod pod) {
        try {
            pod.previousTrack();
        } catch (IllegalStateException e) {
            error(e);
        }
    }

    private static void tryDelete(PPod pod, int index) {
        try {
            pod.deleteFile(index);
            System.out.println("Apagado o ficheiro no índice " + index);
        } catch (IllegalStateException | IndexOutOfBoundsException e) {
            error(e);
        }
    }

    private static void error(Exception e) {
        System.out.println("[ERRO] " + e.getClass().getSimpleName() + ": " + e.getMessage());
    }

    private static void section(String title) {
        System.out.println();
        System.out.println("===== " + title + " =====");
    }
}
