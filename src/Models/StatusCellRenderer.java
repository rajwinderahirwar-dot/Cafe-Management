/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author rajwi
 */
public class StatusCellRenderer extends DefaultTableCellRenderer {
    
    @Override
    public Component getTableCellRendererComponent(JTable table,Object value,boolean isSelected,boolean hasFocus,int row,int column){
        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        String status = value.toString();
        if(status.equalsIgnoreCase("true")){
            c.setForeground(Color.GREEN);
        }else{
            c.setForeground(Color.RED);
        }
        return c;
        
    }
}
