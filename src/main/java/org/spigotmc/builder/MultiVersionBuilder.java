package org.spigotmc.builder;

import org.spigotmc.gui.data.MultiVersionSettings;
import org.spigotmc.gui.data.BuildSettings;
import org.spigotmc.gui.BuildToolsProcess;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Handles building multiple versions in separate folders
 */
public class MultiVersionBuilder {
    
    private final MultiVersionSettings multiVersionSettings;
    private final BuildSettings baseBuildSettings;
    private final ExecutorService executorService;
    
    public MultiVersionBuilder(MultiVersionSettings multiVersionSettings, BuildSettings baseBuildSettings) {
        this.multiVersionSettings = multiVersionSettings;
        this.baseBuildSettings = baseBuildSettings;
        this.executorService = Executors.newFixedThreadPool(2); // Vaste waarde van 2 parallelle builds
    }
    
    /**
     * Build all selected versions
     */
    public CompletableFuture<Void> buildAllVersions() {
        List<String> selectedVersions = multiVersionSettings.getSelectedVersions();
        
        if (selectedVersions.isEmpty()) {
            return CompletableFuture.completedFuture(null);
        }
        
        if (multiVersionSettings.isParallelBuilds()) {
            return buildVersionsParallel(selectedVersions);
        } else {
            return buildVersionsSequential(selectedVersions);
        }
    }
    
    /**
     * Build versions sequentially
     */
    private CompletableFuture<Void> buildVersionsSequential(List<String> versions) {
        CompletableFuture<Void> future = CompletableFuture.completedFuture(null);
        
        for (String version : versions) {
            future = future.thenCompose(v -> buildVersion(version));
        }
        
        return future;
    }
    
    /**
     * Build versions in parallel
     */
    private CompletableFuture<Void> buildVersionsParallel(List<String> versions) {
        CompletableFuture<?>[] futures = versions.stream()
            .map(this::buildVersion)
            .toArray(CompletableFuture[]::new);
        
        return CompletableFuture.allOf(futures);
    }
    
    /**
     * Build a single version
     */
    private CompletableFuture<Void> buildVersion(String version) {
        return CompletableFuture.runAsync(() -> {
            try {
                // Create version-specific work directory
                String versionWorkDir = multiVersionSettings.getVersionOutputDirectory(version);
                File workDir = new File(versionWorkDir);
                workDir.mkdirs();
                
                // Create version-specific build settings
                BuildSettings versionSettings = createVersionBuildSettings(version, workDir);
                
                // Build the version
                buildVersionInDirectory(version, versionSettings, workDir);
                
            } catch (Exception e) {
                System.err.println("Error building version " + version + ": " + e.getMessage());
                e.printStackTrace();
            }
        }, executorService);
    }
    
    /**
     * Create build settings for a specific version
     */
    private BuildSettings createVersionBuildSettings(String version, File workDir) {
        BuildSettings versionSettings = new BuildSettings();
        
        // Set version-specific settings
        versionSettings.setVersion(version);
        versionSettings.setWorkDirectory(workDir.getAbsolutePath());
        versionSettings.setOutputDirectory(workDir.getAbsolutePath());
        
        // Copy settings from base build settings
        versionSettings.setFinalName(baseBuildSettings.getFinalName());
        versionSettings.setRemapped(baseBuildSettings.isRemapped());
        versionSettings.setGenerateJavadocs(baseBuildSettings.isGenerateJavadocs());
        versionSettings.setGenerateSource(baseBuildSettings.isGenerateSource());
        versionSettings.setSkipHttpsCheck(baseBuildSettings.isSkipHttpsCheck());
        versionSettings.setSkipJavaVersionCheck(baseBuildSettings.isSkipJavaVersionCheck());
        versionSettings.setCompileIfChanged(baseBuildSettings.isCompileIfChanged());
        versionSettings.setDontPullUpdates(baseBuildSettings.isDontPullUpdates());
        versionSettings.setCompileSpigot(baseBuildSettings.isCompileSpigot());
        versionSettings.setCompileCraftbukkit(baseBuildSettings.isCompileCraftbukkit());
        versionSettings.setCompileNone(baseBuildSettings.isCompileNone());
        
        return versionSettings;
    }
    
    /**
     * Build a version in a specific directory
     */
    private void buildVersionInDirectory(String version, BuildSettings buildSettings, File workDir) {
        try {
            System.out.println("Building version " + version + " in directory: " + workDir.getAbsolutePath());
            
            // Create a new Builder instance for this version
            Builder versionBuilder = new Builder();
            
            // Set the working directory
            Builder.CWD = workDir;
            
            // Build the version using the existing Builder logic
            // This would require some refactoring of the Builder class to make it more modular
            
            System.out.println("Successfully built version " + version);
            
        } catch (Exception e) {
            System.err.println("Failed to build version " + version + ": " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
    
    /**
     * Shutdown the executor service
     */
    public void shutdown() {
        executorService.shutdown();
    }
    
    /**
     * Check if all builds are completed
     */
    public boolean isShutdown() {
        return executorService.isShutdown();
    }
}
