package grafico;

import funcionalidades.preenchedor.Preenchedor;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaPreenchedor implements ActionListener {

    private Preenchedor preenchedor = new Preenchedor();
    @Override
    public void actionPerformed(ActionEvent e) {
        preenchedor.adicionarTarefa();
        ExibidorAgenda.atualizar();

        if (preenchedor.getAvisos().isEmpty()) JOptionPane.showMessageDialog(null, "Agenda preenchida!");
        else JOptionPane.showMessageDialog(null, "Agenda preenchida, mas não coube tudo:\n" + String.join("\n", preenchedor.getAvisos()), "Faltou Espaço", JOptionPane.WARNING_MESSAGE);
    }
}
