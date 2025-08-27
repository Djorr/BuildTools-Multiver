# BuildTools Multi-Version Support

**⚠️ This is a fork of the original [BuildTools project](https://hub.spigotmc.org/stash/projects/SPIGOT/repos/buildtools/browse) by SpigotMC.**

This application has been extended with support for building multiple Minecraft versions simultaneously, where each version is stored in a separate folder.

## About the Original Project

BuildTools is the official build system of SpigotMC for compiling Spigot, CraftBukkit and Bukkit. The original project can be found at:
- **Repository**: [https://hub.spigotmc.org/stash/projects/SPIGOT/repos/buildtools/browse](https://hub.spigotmc.org/stash/projects/SPIGOT/repos/buildtools/browse)
- **Project**: SpigotMC BuildTools
- **License**: GPL-3.0 (see LICENSE file)

## New Features

### 1. Multi-Version Panel
- **Version Selection**: Select multiple versions from the available list
- **Version Management**: Add/remove versions and clear all selections
- **Output Directory**: Configure the base output directory for all versions
- **Version Folders**: Choose whether each version should be stored in a separate folder
- **Parallel Builds**: Enable/disable parallel building and configure the maximum number of simultaneous builds

### 2. Version Folder Structure
When you build multiple versions, the following structure is created:

```
versions/
├── 1.8.8/
│   ├── work/
│   ├── Spigot/
│   ├── CraftBukkit/
│   └── server.jar
├── 1.12.2/
│   ├── work/
│   ├── Spigot/
│   ├── CraftBukkit/
│   └── server.jar
└── 1.16.5/
    ├── work/
    ├── Spigot/
    ├── CraftBukkit/
    └── server.jar
```

### 3. Usage

#### Mode Selection
At the top of the interface, you can choose between two modes:
- **Single Version**: Default mode for building one version
- **Multi-Version**: Extended mode for building multiple versions

#### Building Single Version
1. Select "Single Version" mode (default)
2. Select a version in the "Select Version" dropdown
3. Configure your build settings
4. Click "Compile"

#### Building Multiple Versions
1. Select "Multi-Version" mode
2. Select the desired versions from the "Available Versions" list
3. Click "Add →" to add versions to your build list
4. Configure the output directory and other settings
5. Click "Compile Multiple Versions" to build all selected versions

### 4. Configuration Options

#### Output Directory
- **Base Directory**: Default set to the current working directory
- **Version Folders**: Default checked - each version gets a separate folder

#### Parallel Builds
- **Parallel Builds**: Enable to build multiple versions simultaneously
- **Max Parallel Builds**: Fixed value of 2 simultaneous builds for optimal performance

### 5. Benefits

1. **Time Saving**: Build multiple versions at once
2. **Organized**: Each version gets its own folder
3. **Flexible**: Choose between sequential and parallel building
4. **Clear**: Clear separation between different versions
5. **Reusable**: Reuse existing build settings

### 6. Technical Details

#### MultiVersionSettings
- Manages selected versions
- Configures output directories
- Manages parallel build settings

#### MultiVersionBuilder
- Handles building multiple versions
- Supports both sequential and parallel building
- Uses thread pools for parallel builds

#### MultiVersionPanel
- User interface for version selection
- Configuration of build settings
- Real-time feedback during building

### 7. Best Practices

1. **Version Selection**: Only select versions you actually need
2. **Output Directory**: Use a clear, organized folder structure
3. **Parallel Builds**: Use parallel builds for faster processing, but watch your system resources
4. **Resource Management**: Ensure sufficient disk space and memory for multiple builds

### 8. Troubleshooting

#### Common Issues
1. **Insufficient Disk Space**: Ensure sufficient space for all versions
2. **Java Version Conflicts**: Different Minecraft versions may require different Java versions
3. **Network Timeouts**: Timeouts may occur when downloading multiple versions

#### Solutions
1. **Free Up Space**: Remove old build folders
2. **Java Versions**: Ensure multiple Java installations
3. **Network Settings**: Increase timeout values if necessary

## Conclusion

This extension makes BuildTools much more powerful and user-friendly for users who need to maintain multiple Minecraft versions. The organized folder structure and flexible build options make it easy to manage and build different versions.
