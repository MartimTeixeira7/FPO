package com.mycompany.pp_fp11;

/**
 *
 * @author Utilizador
 */
public abstract class AbstractInsertionSort implements SortAlgorithm {

    @Override
    public void sort(File[] files, int count) {
        for (int i = 1; i < count; i++) {
            File key = files[i];
            int j = i - 1;
            while (j >= 0 && comesBefore(key, files[j])) {
                files[j + 1] = files[j];
                j--;
            }
            files[j + 1] = key;
        }
    }

    
    protected abstract boolean comesBefore(File a, File b);
}
