package com.sorald;

import javax.swing.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.dnd.*;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class DragAndDropFile extends javax.swing.JFrame {
    private JScrollPane scrollPane;
    private JTextArea textArea;
    private JTabbedPane tabbedPane2;

    public DragAndDropFile() {

        //initComponents();
        textArea = new JTextArea();
        scrollPane = new JScrollPane(textArea);
        tabbedPane2 = new JTabbedPane();
        this.add(tabbedPane2);
        enableDragAndDrop();

    }

    private void newFileActionPerformed(java.awt.event.ActionEvent evt) {
        //tabbedPane.add(scrollPane);
    }

    private void enableDragAndDrop() {

        // Remove the unused "target" local variable. (CODE_SMELL, minor)
        DropTarget target = new DropTarget(this, new DropTargetListener(){
            public void dragEnter(DropTargetDragEvent e) {
                // Do nothing
            }
            public void dragExit(DropTargetEvent e) {
                // Do nothing
            }
            public void dragOver(DropTargetDragEvent e) {
                // Do nothing
            }
            public void dropActionChanged(DropTargetDragEvent e) {
                // Do nothing
            }
            public void drop(DropTargetDropEvent e) {
                try {
                    e.acceptDrop(DnDConstants.ACTION_COPY_OR_MOVE);
                    List list = (List) e.getTransferable().getTransferData(DataFlavor.javaFileListFlavor);
                    File file = (File) list.get(0);

                    JTextArea newTabTextArea = new JTextArea();
                    // Remove this unused "target" local variable. (CODE_SMELL, minor)
                    DropTarget target = new DropTarget(newTabTextArea, this);
                    newTabTextArea.read(new FileReader(file), null);
                    newTabTextArea.setCaretPosition(0);
                    tabbedPane2.add(newTabTextArea);
                    int tabIndex = tabbedPane2.indexOfComponent(newTabTextArea);
                    tabbedPane2.setSelectedIndex(tabIndex);
                    tabbedPane2.setTitleAt(tabIndex, file.getName());
                } catch (Exception ex){}
            }
        });
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info :  javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(DragAndDropFile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DragAndDropFile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DragAndDropFile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DragAndDropFile.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DragAndDropFile().setVisible(true);
            }
        });
    }
}
// Remove this unused "file" private field. (CODE_SMELL, major)
private javax.swing.JMenu file;
private javax.swing.JMenuBar jMenuBar1;
private javax.swing.JMenuItem newFile;
private javax.swing.JTabbedPane tabbedPane;


Note: The `target` local variable is no longer used, and it was added in the code.