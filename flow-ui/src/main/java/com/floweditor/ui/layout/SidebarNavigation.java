package com.floweditor.ui.layout;

import com.floweditor.core.AppState;
import com.floweditor.ui.components.sidebar.*;
import com.floweditor.ui.components.sidebar.model.SidebarItemModel;
import com.floweditor.ui.components.sidebar.model.SidebarSectionData;
import com.floweditor.ui.components.sidebar.utils.SidebarStateStorage;
import com.floweditor.ui.events.SidebarEvent;
import com.floweditor.ui.events.SidebarEventBus;
import io.qt.core.Qt;
import io.qt.gui.QIcon;
import io.qt.widgets.*;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class SidebarNavigation extends QFrame {
    private final Map<String, QFrame> sectionContainers = new HashMap<>();
    private final Map<String, QToolButton> headers = new HashMap<>();
    private static final int EXPANDED_WIDTH = 200;
    private static final int COLLAPSED_WIDTH = 52;
    private boolean expanded = true;
    private final Map<String, QPushButton> buttons = new LinkedHashMap<>();
    private final Map<String, QLabel> badges = new LinkedHashMap<>();
    private static Map<String, Boolean> sidebarStates = new HashMap<>();


    public SidebarNavigation(QMainWindow window) {
        setObjectName("Sidebar");

        // Load state
        sidebarStates = SidebarStateStorage.loadState();

        Sidebar sidebar = new Sidebar();

        SidebarSectionData[] sections = SidebarConfigLoader.loadSectionsFromResource("sidebar_profiles/sidebar.json");

        for (SidebarSectionData sectionData : sections) {
            SidebarSection section = new SidebarSection(sectionData.getSection());
            for (SidebarItemModel item : sectionData.getItems()) {
                SidebarItem widget = new SidebarItem(item.getLabel(), new QIcon(item.getIconPath()), () -> {
                    System.out.println("Clicked: " + item.getId());
                });
                widget.setBadge(item.getBadge());
                widget.setVisible(item.isVisible());
                section.addItem(widget);
            }
            sidebar.addSection(section);
        }

        // Plugin reloading
        SidebarPluginManager.loadPluginsFromDir("plugins", sidebar);

        // Dock sidebar
        SidebarDockManager.dockSidebar(window, sidebar, Qt.DockWidgetArea.LeftDockWidgetArea);

        // Theme switching
        QPushButton lightBtn = new QPushButton("Light Theme");
        QPushButton darkBtn = new QPushButton("Dark Theme");
        lightBtn.clicked.connect(() -> SidebarThemeManager.applyTheme(window, "themes/light.qss"));
        darkBtn.clicked.connect(() -> SidebarThemeManager.applyTheme(window, "themes/dark.qss"));

        QVBoxLayout rightLayout = new QVBoxLayout();
        rightLayout.addWidget(lightBtn);
        rightLayout.addWidget(darkBtn);
        rightLayout.addStretch();
        QWidget rightPanel = new QWidget();
        rightPanel.setLayout(rightLayout);

        QWidget central = new QWidget();
        QHBoxLayout layout = new QHBoxLayout(central);
        layout.addWidget(rightPanel);
        applyTheme();
//        layout.addStretch();
    }


    public void setExpanded(boolean expanded) {
        this.expanded = expanded;
        setFixedWidth(expanded ? EXPANDED_WIDTH : COLLAPSED_WIDTH);
        for (QToolButton header : headers.values()) {
            header.setText(expanded ? header.toolTip() : "");
        }
    }

    private void refreshSecretsSection() {
        SidebarEventBus.getInstance().emit(
                SidebarEvent.with("Secrets", SidebarEvent.Type.VaultRefreshRequested, null)
        );
    }

    private void reloadWorkflows() {
        SidebarEventBus.getInstance().emit(
                SidebarEvent.with("Workflows", SidebarEvent.Type.WorkflowListReload, null)
        );
    }

    private void openSettingsPanel() {
        SidebarEventBus.getInstance().emit(
                SidebarEvent.with("Settings", SidebarEvent.Type.SettingsOpened, null)
        );
    }

    private void applyTheme() {
        String theme = AppState.getString("theme", "dark");
        if ("dark".equalsIgnoreCase(theme)) {
            setStyleSheet("""
                #Sidebar {
                    background-color: #1e1e1e;
                    border-right: 1px solid #2a2a2a;
                }
                #SectionContainer {
                    background-color: transparent;
                }
            """);
        } else {
            setStyleSheet("""
                #Sidebar {
                    background-color: #f0f0f0;
                    border-right: 1px solid #ccc;
                }
                #SectionContainer {
                    background-color: transparent;
                }
            """);
        }
    }
}
