package com.sorald;


import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class JtableModel extends AbstractTableModel {

List list, oddList, evenList;
String col_names[] = {"First", "Second"};

public JtableModel(List list) {
    this.list = list;

}

public void myFormatting(){

    this.oddList = new ArrayList();
    this.evenList = new ArrayList();
    for (int i = 0; i < list.size(); i++) {
        if (i % 2 == 0) {
            this.evenList.add(list.get(i));
        } else {
            this.oddList.add(list.get(i));
        }
    }
}



@Override
public int getRowCount() {
    return evenList.size();
}

@Override
public int getColumnCount() {
    return col_names.length;
}

@Override
public Object getValueAt(int rowIndex, int columnIndex) {

    switch (columnIndex) {
        case 0:
            try {
                return evenList.get(rowIndex);
            } catch (Exception e) {

            }
        case 1:
            try {
                return oddList.get(rowIndex);
            } catch (Exception  e) {
               //find out how you can validate this 

            }
    }

    return new String();
}
}

