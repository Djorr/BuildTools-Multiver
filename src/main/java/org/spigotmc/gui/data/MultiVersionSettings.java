package org.spigotmc.gui.data;

import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

/**
 * Contains settings for building multiple versions simultaneously.
 */
@Getter
@Setter
public final class MultiVersionSettings {
    
    private List<String> selectedVersions = new ArrayList<>();
    private String baseOutputDirectory = "";
    private boolean createVersionFolders = true;
    private boolean parallelBuilds = false;
    
    public MultiVersionSettings() {}
    
    /**
     * Add a version to the build list
     */
    public void addVersion(String version) {
        if (!selectedVersions.contains(version)) {
            selectedVersions.add(version);
        }
    }
    
    /**
     * Remove a version from the build list
     */
    public void removeVersion(String version) {
        selectedVersions.remove(version);
    }
    
    /**
     * Clear all selected versions
     */
    public void clearVersions() {
        selectedVersions.clear();
    }
    
    /**
     * Get the number of selected versions
     */
    public int getVersionCount() {
        return selectedVersions.size();
    }
    
    /**
     * Check if a specific version is selected
     */
    public boolean isVersionSelected(String version) {
        return selectedVersions.contains(version);
    }
    
    /**
     * Generate output directory path for a specific version
     */
    public String getVersionOutputDirectory(String version) {
        if (baseOutputDirectory.isEmpty()) {
            return "versions/" + version;
        }
        
        if (createVersionFolders) {
            return baseOutputDirectory + "/" + version;
        } else {
            return baseOutputDirectory;
        }
    }
    
    /**
     * Get all version output directories
     */
    public List<String> getAllVersionOutputDirectories() {
        List<String> directories = new ArrayList<>();
        for (String version : selectedVersions) {
            directories.add(getVersionOutputDirectory(version));
        }
        return directories;
    }
}
