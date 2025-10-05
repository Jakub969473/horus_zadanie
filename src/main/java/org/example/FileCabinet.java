package org.example;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class FileCabinet implements Cabinet {
    private List<Folder> folders;

    @Override
    public Optional<Folder> findFolderByName(String name) {
        return this.flattenFolders().filter(f -> f.getName().equals(name)).findFirst();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        return this.flattenFolders().filter(f -> f.getSize().equals(size)).toList();
    }

    @Override
    public int count() {
        return (int) this.flattenFolders().count();
    }

    private Stream<Folder> flattenFolder(Folder folder) {
        if (folder instanceof MultiFolder multi) {
            return Stream.concat(
                    Stream.of(folder),
                    multi.getFolders().stream().flatMap(this::flattenFolder)
            );
        } else {
            return Stream.of(folder);
        }
    }

    private Stream<Folder> flattenFolders() {
        return folders == null ? Stream.empty() : folders.stream().flatMap(this::flattenFolder);
    }
}
