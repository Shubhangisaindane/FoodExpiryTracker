/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author SHUBHANGI SAINDANE
 */
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.time.LocalDate;


public class ExpiryCellRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus,
                                                   int row, int column) {

        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        try {
            // Assuming expiryMonth is at column index 3
            String expiryMonthStr = table.getModel().getValueAt(row, 3).toString().trim();

            // Convert expiryMonthStr to a number
            int expiryMonthNum = parseMonth(expiryMonthStr); // 1=Jan, 2=Feb, ..., 12=Dec

            int currentMonth = LocalDate.now().getMonthValue();
            int nextMonth = currentMonth == 12 ? 1 : currentMonth + 1;

            if (expiryMonthNum == currentMonth || expiryMonthNum == nextMonth) {
                c.setBackground(Color.RED);
                c.setForeground(Color.WHITE);
            } else {
                c.setBackground(Color.WHITE);
                c.setForeground(Color.BLACK);
            }

        } catch (Exception e) {
            c.setBackground(Color.WHITE);
            c.setForeground(Color.BLACK);
        }

        return c;
    }

    private int parseMonth(String month) {
        month = month.toLowerCase();
        switch (month) {
            case "january": case "jan": return 1;
            case "february": case "feb": return 2;
            case "march": case "mar": return 3;
            case "april": case "apr": return 4;
            case "may": return 5;
            case "june": case "jun": return 6;
            case "july": case "jul": return 7;
            case "august": case "aug": return 8;
            case "september": case "sep": return 9;
            case "october": case "oct": return 10;
            case "november": case "nov": return 11;
            case "december": case "dec": return 12;
            default:
                // If user enters a number string like "10"
                return Integer.parseInt(month);
        }
    }
}
