package com.sorald;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;
/*
* simple demo to load file to textarea
*/
public class FileLoaderTest {
    public static void main(String[] args) throws IOException{
        SwingUtilities.invokeLater(new Runnable(){

            @Override
            public void run() {
                // TODO Auto-generated method stub
                JFrame frame = new JFrame("Load File Demo");
                JPanel panel = new JPanel();
                JButton btnLoad = new JButton("Load File");
                final JTextArea textArea = new JTextArea(10,20);
                btnLoad.addActionListener(new ActionListener(){

                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // TODO Auto-generated method stub
                        JFileChooser fileChooser = new JFileChooser();
                        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
                        fileChooser.setCurrentDirectory(new File(System.getProperty("user.home")));
                        fileChooser.setFileFilter(new FileNameExtensionFilter
                                  ("Text File", "txt"));
                        fileChooser.setAcceptAllFileFilterUsed(false);
                        while(true)
                        {
                            if(fileChooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION ) {

                                if(!fileChooser.getSelectedFile().exists()) {
                                    JOptionPane.showMessageDialog(fileChooser, 
                                            "You must select an existing file!","open File",
                                            JOptionPane.ERROR_MESSAGE);//continue
                                }else {
                                    //read file to the textArea
                                    File file = fileChooser.getSelectedFile();
                                    try {
                                        Scanner scanner = new Scanner(new  BufferedReader
                                                   (new FileReader( file)));
                                         while(scanner.hasNext()) {
                                             textArea.append(scanner.nextLine()+"\n");
                                          }
                                         scanner.close();
                                    } catch (FileNotFoundException e1) {
                                        // TODO Auto-generated catch block
                                        e1.printStackTrace();
                                    }
                                    break;//successfully open break
                                }
                            }else {
                                break;//user cancel open break
                            }
                        }
                    }
                });
                JScrollPane scrollPane = new JScrollPane(textArea);
                panel.add(btnLoad);
                frame.add(panel,BorderLayout.NORTH);
                frame.add(scrollPane,BorderLayout.CENTER);
                frame.setSize(400, 400);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setVisible(true);
            }
        });
    }
}

