package com.floweditor.editor.vault.ui;

import com.floweditor.editor.vault.SecureVault;
import com.floweditor.editor.vault.util.VaultInactivityFilter;
import com.floweditor.editor.events.SidebarEvent;
import com.floweditor.editor.events.SidebarEventBus;

import io.qt.gui.QIcon;
import io.qt.widgets.*;
import io.qt.core.*;

public class VaultAdminPanel extends QDockWidget {
    private static final long AUTO_LOCK_DELAY_MS = 5 * 60 * 1000; // 5 minutes
    private static QTimer inactivityTimer = new QTimer();
    private static boolean sessionAuthenticated = false;
    private boolean authenticated = false;
    private final QWidget content = new QWidget();
    private final QPushButton unlockButton = new QPushButton("Unlock Vault");

    public VaultAdminPanel() {
        if (!sessionAuthenticated && !requestAccess()) {
            this.setEnabled(false);
            this.setWindowTitle("Vault Locked 🔒");
            unlockButton.setIcon(new QIcon(getClass().getResource("/icons/lock.svg").getPath()));
            return;
        }

        QVBoxLayout layout = new QVBoxLayout(content);

        QTabWidget tabWidget = new QTabWidget();
        tabWidget.addTab(new VaultManagerPanel(), "Vault Secrets");
        tabWidget.addTab(new VaultAuditPanel(), "Audit Log");

        layout.addWidget(tabWidget);

        unlockButton.setStyleSheet("""
            QPushButton {
                padding: 6px 12px;
                border: 1px solid #888;
                border-radius: 6px;
                background-color: #f0f0f0;
            }
            QPushButton:hover {
                background-color: #e0e0e0;
            }
            QPushButton:focus {
                border-color: #0078d7;
                background-color: #e6f0fa;
            }
        """);
        unlockButton.setToolTip("Re-authenticate to access the vault");
        unlockButton.setIcon(new QIcon(getClass().getResource("/icons/lock.svg").getPath()));
        unlockButton.setVisible(false);

        unlockButton.clicked.connect(() -> {
            if (requestAccess()) {
                this.setEnabled(true);
                this.setWindowTitle("Vault Administration");
                unlockButton.setIcon(new QIcon(getClass().getResource("/icons/unlock.svg").getPath()));
                unlockButton.setVisible(false);
                restartInactivityTimer();
            }
        });

        layout.addWidget(unlockButton);
        this.setWidget(content);
        this.setWindowTitle("Vault Administration");

        // Start inactivity auto-lock
        inactivityTimer.setSingleShot(true);
        inactivityTimer.timeout.connect(this::autoLock);
        restartInactivityTimer();

        // Reset timer on user interaction
        content.installEventFilter(new VaultInactivityFilter(this::restartInactivityTimer));
        SidebarEventBus.getInstance().subscribe(event -> {
            if (event.type == SidebarEvent.Type.VaultRefreshRequested &&
                    "Secrets".equalsIgnoreCase(event.sectionName)) {
                QMetaObject.invokeMethod(() -> {
                    System.out.println("🔁 Vault refresh triggered by sidebar event.");
                    refreshSecrets();
                });
            }
        });

    }

    private void refreshSecrets() {
        // TODO: Implement actual refresh logic for VaultManagerPanel
        QMessageBox.information(this, "Vault", "Vault secrets refreshed.");
    }

    private boolean requestAccess() {
        QInputDialog dialog = new QInputDialog();
        dialog.setWindowTitle("Authenticate Vault Access");
        dialog.setLabelText("Enter vault password:");
        dialog.setTextEchoMode(QLineEdit.EchoMode.Password);
        if (dialog.exec() == 1) {
            try {
                char[] pw = dialog.textValue().toCharArray();
                SecureVault.getInstance().initialize(pw);
                authenticated = true;
                sessionAuthenticated = true;
                return true;
            } catch (Exception e) {
                QMessageBox.critical(this, "Access Denied", "Failed to unlock vault: " + e.getMessage());
            }
        }
        return false;
    }

    private void restartInactivityTimer() {
        inactivityTimer.stop();
        inactivityTimer.start((int) AUTO_LOCK_DELAY_MS);
    }

    private void autoLock() {
        sessionAuthenticated = false;
        this.setEnabled(false);
        unlockButton.setVisible(true);
        this.setWindowTitle("Vault Locked (Timeout) 🔒");
        unlockButton.setIcon(new QIcon(getClass().getResource("/icons/lock.svg").getPath()));
        QMessageBox.information(this, "Session Expired", "Vault locked due to inactivity.");
    }
}
