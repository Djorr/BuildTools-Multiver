package org.spigotmc.gui.panels.general;

import org.spigotmc.gui.data.MultiVersionSettings;
import org.spigotmc.gui.data.BuildData;
import org.spigotmc.gui.data.BuildSettings;
import org.spigotmc.builder.Builder;
import org.spigotmc.utils.Constants;
import org.spigotmc.utils.SwingUtils;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.List;

public class MultiVersionPanel extends JPanel {

    private final MultiVersionSettings multiVersionSettings;
    private final BuildData buildData;
    private final BuildSettings buildSettings;
    
    private JList<String> availableVersionsList;
    private JList<String> selectedVersionsList;
    private JButton addVersionButton;
    private JButton removeVersionButton;
    private JButton clearAllButton;
    private JTextField baseOutputDirField;
    private JButton selectOutputDirButton;
    private JCheckBox createVersionFoldersCheckBox;
    private JCheckBox parallelBuildsCheckBox;
    
    public MultiVersionPanel(MultiVersionSettings multiVersionSettings, BuildData buildData, BuildSettings buildSettings) {
        this.multiVersionSettings = multiVersionSettings;
        this.buildData = buildData;
        this.buildSettings = buildSettings;
        
        // Stel standaard instellingen in
        multiVersionSettings.setBaseOutputDirectory(Builder.CWD.toString());
        multiVersionSettings.setCreateVersionFolders(true);
        multiVersionSettings.setParallelBuilds(false);
        
        setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createEtchedBorder(),
            "Multi-Version Build Settings",
            TitledBorder.LEFT,
            TitledBorder.TOP,
            Constants.GENERAL_FONT
        ));
        
        initComponents();
        setupLayout();
        setupListeners();
        
        // Update de UI met de standaard instellingen
        updateUIFromSettings();
    }
    
    private void initComponents() {
        // Available versions list
        availableVersionsList = new JList<>();
        availableVersionsList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        availableVersionsList.setFont(Constants.GENERAL_FONT);
        
        // Selected versions list
        selectedVersionsList = new JList<>();
        selectedVersionsList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        selectedVersionsList.setFont(Constants.GENERAL_FONT);
        
        // Buttons
        addVersionButton = new JButton("Add →");
        addVersionButton.setFont(Constants.GENERAL_FONT);
        addVersionButton.setToolTipText("Add selected version to build list");
        
        removeVersionButton = new JButton("← Remove");
        removeVersionButton.setFont(Constants.GENERAL_FONT);
        removeVersionButton.setToolTipText("Remove selected version from build list");
        
        clearAllButton = new JButton("Clear All");
        clearAllButton.setFont(Constants.GENERAL_FONT);
        clearAllButton.setToolTipText("Clear all selected versions");
        
        // Output directory settings
        baseOutputDirField = new JTextField();
        baseOutputDirField.setFont(Constants.GENERAL_FONT);
        baseOutputDirField.setToolTipText("Base output directory for all versions");
        
        selectOutputDirButton = new JButton("Browse");
        selectOutputDirButton.setFont(Constants.GENERAL_FONT);
        selectOutputDirButton.setToolTipText("Select base output directory");
        
        createVersionFoldersCheckBox = new JCheckBox("Create separate folders for each version");
        createVersionFoldersCheckBox.setFont(Constants.GENERAL_FONT);
        createVersionFoldersCheckBox.setSelected(true);
        
        // Parallel build settings
        parallelBuildsCheckBox = new JCheckBox("Enable parallel builds");
        parallelBuildsCheckBox.setFont(Constants.GENERAL_FONT);
        parallelBuildsCheckBox.setToolTipText("Build multiple versions simultaneously");
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout(10, 10));
        
        // Main content panel
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Version selection panel
        JPanel versionSelectionPanel = new JPanel(new BorderLayout(10, 10));
        versionSelectionPanel.setBorder(BorderFactory.createTitledBorder("Version Selection"));
        
        // Lists panel
        JPanel listsPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        
        // Available versions
        JPanel availablePanel = new JPanel(new BorderLayout(5, 5));
        availablePanel.add(new JLabel("Available Versions:"), BorderLayout.NORTH);
        availablePanel.add(new JScrollPane(availableVersionsList), BorderLayout.CENTER);
        listsPanel.add(availablePanel);
        
        // Buttons panel
        JPanel buttonsPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        buttonsPanel.add(addVersionButton);
        buttonsPanel.add(removeVersionButton);
        buttonsPanel.add(clearAllButton);
        
        // Selected versions
        JPanel selectedPanel = new JPanel(new BorderLayout(5, 5));
        selectedPanel.add(new JLabel("Selected Versions:"), BorderLayout.NORTH);
        selectedPanel.add(new JScrollPane(selectedVersionsList), BorderLayout.CENTER);
        listsPanel.add(selectedPanel);
        
        versionSelectionPanel.add(listsPanel, BorderLayout.CENTER);
        versionSelectionPanel.add(buttonsPanel, BorderLayout.EAST);
        
        // Settings panel
        JPanel settingsPanel = new JPanel(new GridBagLayout());
        settingsPanel.setBorder(BorderFactory.createTitledBorder("Build Settings"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Output directory
        gbc.gridx = 0; gbc.gridy = 0;
        settingsPanel.add(new JLabel("Base Output Directory:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        settingsPanel.add(baseOutputDirField, gbc);
        
        gbc.gridx = 2; gbc.gridy = 0; gbc.weightx = 0.0;
        settingsPanel.add(selectOutputDirButton, gbc);
        
        // Version folders checkbox
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 3;
        settingsPanel.add(createVersionFoldersCheckBox, gbc);
        
        // Parallel builds
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 3;
        settingsPanel.add(parallelBuildsCheckBox, gbc);
        
        mainPanel.add(versionSelectionPanel, BorderLayout.CENTER);
        mainPanel.add(settingsPanel, BorderLayout.SOUTH);
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private void setupListeners() {
        addVersionButton.addActionListener(e -> addSelectedVersion());
        removeVersionButton.addActionListener(e -> removeSelectedVersion());
        clearAllButton.addActionListener(e -> clearAllVersions());
        selectOutputDirButton.addActionListener(e -> selectOutputDirectory());
        
        createVersionFoldersCheckBox.addActionListener(e -> updateMultiVersionSettings());
        parallelBuildsCheckBox.addActionListener(e -> updateMultiVersionSettings());
        
        baseOutputDirField.addActionListener(e -> updateMultiVersionSettings());
    }
    
    private void updateUIFromSettings() {
        baseOutputDirField.setText(multiVersionSettings.getBaseOutputDirectory());
        createVersionFoldersCheckBox.setSelected(multiVersionSettings.isCreateVersionFolders());
        parallelBuildsCheckBox.setSelected(multiVersionSettings.isParallelBuilds());
    }
    
    private void addSelectedVersion() {
        String selectedVersion = availableVersionsList.getSelectedValue();
        if (selectedVersion != null && !multiVersionSettings.isVersionSelected(selectedVersion)) {
            multiVersionSettings.addVersion(selectedVersion);
            updateSelectedVersionsList();
        }
    }
    
    private void removeSelectedVersion() {
        String selectedVersion = selectedVersionsList.getSelectedValue();
        if (selectedVersion != null) {
            multiVersionSettings.removeVersion(selectedVersion);
            updateSelectedVersionsList();
        }
    }
    
    private void clearAllVersions() {
        multiVersionSettings.clearVersions();
        updateSelectedVersionsList();
    }
    
    private void selectOutputDirectory() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        
        int returnVal = chooser.showOpenDialog(this);
        if (returnVal == JFileChooser.APPROVE_OPTION) {
            File selection = chooser.getSelectedFile();
            baseOutputDirField.setText(selection.getAbsolutePath());
            updateMultiVersionSettings();
        }
    }
    
    private void updateMultiVersionSettings() {
        multiVersionSettings.setBaseOutputDirectory(baseOutputDirField.getText());
        multiVersionSettings.setCreateVersionFolders(createVersionFoldersCheckBox.isSelected());
        multiVersionSettings.setParallelBuilds(parallelBuildsCheckBox.isSelected());
    }
    
    public void setAvailableVersions(List<String> versions) {
        availableVersionsList.setListData(versions.toArray(new String[0]));
    }
    
    private void updateSelectedVersionsList() {
        selectedVersionsList.setListData(multiVersionSettings.getSelectedVersions().toArray(new String[0]));
    }
    
    public MultiVersionSettings getMultiVersionSettings() {
        return multiVersionSettings;
    }
    
    public boolean hasSelectedVersions() {
        return multiVersionSettings.getVersionCount() > 0;
    }
}
