package view;

import static com.mysql.cj.conf.PropertyKey.logger;
import java.sql.PreparedStatement;
import java.sql.*;
import dao.ModuloConexao;
import java.awt.HeadlessException;
import javax.swing.JOptionPane;
import net.proteanit.sql.DbUtils;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
/**
 *
 * @author Pichau
 */
public class TelaDashboard extends javax.swing.JFrame {
    // Adicione estas linhas logo abaixo da abertura da classe
    Connection conexao = null;
    PreparedStatement pst = null;
    
    public TelaDashboard() {
        initComponents();
        conexao = ModuloConexao.conector(); // Inicializa a conexão aqui
        listarUsuarios();
    }
    public void listarUsuarios() {
        Connection conexao = ModuloConexao.conector();
        // SQL configurado para buscar Professores e Alunos
        String sqlProf = "SELECT id_usuario as ID, nome as Nome, turma as Turma FROM usuarios WHERE perfil='Professor'";
        String sqlAluno = "SELECT id_usuario as ID, nome as Nome, contato as Contato, turma as Turma FROM usuarios WHERE perfil='Aluno'";

        try {
            if (conexao != null) {
                // Preenche a tabela de Professores
                PreparedStatement pstProf = conexao.prepareStatement(sqlProf);
                ResultSet rsProf = pstProf.executeQuery();
                tblProfessores.setModel(DbUtils.resultSetToTableModel(rsProf));

                // Preenche a tabela de Alunos
                PreparedStatement pstAluno = conexao.prepareStatement(sqlAluno);
                ResultSet rsAluno = pstAluno.executeQuery();
                tblAlunos.setModel(DbUtils.resultSetToTableModel(rsAluno));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao carregar dados: " + e);
        }
    }
    // ... os métodos initComponents e eventos dos botões ficam aqui embaixo
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblAlunos = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblProfessores = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        Excluir = new javax.swing.JButton();
        Editar1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel1.setText("DASHBOARD");

        tblAlunos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblAlunos);

        tblProfessores.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblProfessores);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel2.setText("Alunos");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel3.setText("Professores");

        Excluir.setText("Excluir");
        Excluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExcluirActionPerformed(evt);
            }
        });

        Editar1.setText("Editar");
        Editar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Editar1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(79, 79, 79)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(102, 102, 102))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(147, 147, 147))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(Excluir, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(69, 69, 69))))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(77, 77, 77)
                    .addComponent(Editar1, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(322, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addComponent(Excluir, javax.swing.GroupLayout.DEFAULT_SIZE, 71, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(372, 372, 372)
                    .addComponent(Editar1, javax.swing.GroupLayout.DEFAULT_SIZE, 73, Short.MAX_VALUE)
                    .addGap(2, 2, 2)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExcluirActionPerformed
                           
    // 1. Verifica qual tabela tem uma linha selecionada
    int linhaProf = tblProfessores.getSelectedRow();
    int linhaAlu = tblAlunos.getSelectedRow();
    
    String id_user = "";

    // Lógica para capturar o ID correto
    if (linhaProf != -1) {
        id_user = tblProfessores.getModel().getValueAt(linhaProf, 0).toString();
    } else if (linhaAlu != -1) {
        id_user = tblAlunos.getModel().getValueAt(linhaAlu, 0).toString();
    }

    // 2. Se ninguém foi selecionado, avisa o usuário e para o código
    if (id_user.equals("")) {
        JOptionPane.showMessageDialog(null, "Por favor, seleciona um registo numa das tabelas para excluir.");
        return; 
    }

    // 3. Confirmação de segurança
    int confirma = JOptionPane.showConfirmDialog(null, "Tens a certeza que desejas remover este registo?", "Atenção", JOptionPane.YES_NO_OPTION);
    
    if (confirma == JOptionPane.YES_OPTION) {
        String sql = "DELETE FROM usuarios WHERE id_usuario=?";
        try {
            pst = conexao.prepareStatement(sql);
            pst.setString(1, id_user);
            int apagado = pst.executeUpdate();
            
            if (apagado > 0) {
                JOptionPane.showMessageDialog(null, "Registo removido com sucesso!");
                
                // 4. Atualiza as tabelas e limpa seleções
                listarUsuarios(); 
                tblProfessores.clearSelection();
                tblAlunos.clearSelection();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao excluir: " + e.getMessage());
        }
    }
    }//GEN-LAST:event_ExcluirActionPerformed

    private void Editar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Editar1ActionPerformed
        int linhaProf = tblProfessores.getSelectedRow();
    int linhaAlu = tblAlunos.getSelectedRow();

    if (linhaAlu != -1) {
        // Captura os dados da linha selecionada
        String id_aluno = tblAlunos.getModel().getValueAt(linhaAlu, 0).toString();
        String turmaAlu = tblAlunos.getModel().getValueAt(linhaAlu, 3).toString();

        // Abre a tela passando a turma para evitar o erro de construtor
        TelaCadAluno editAluno = new TelaCadAluno(turmaAlu); 
        editAluno.setVisible(true);
        editAluno.setLocationRelativeTo(null);
        
        // Envia o ID para a tela carregar os dados do banco
        editAluno.preencherCampos(id_aluno); 

    } else if (linhaProf != -1) {
        String id_prof = tblProfessores.getModel().getValueAt(linhaProf, 0).toString();
        // Lógica similar para TelaCadProfessor se você a tiver configurada
        JOptionPane.showMessageDialog(null, "Edição de Professor em desenvolvimento para o ID: " + id_prof);
    } else {
        JOptionPane.showMessageDialog(null, "Selecione um registro para editar!");
    }
    }//GEN-LAST:event_Editar1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new TelaDashboard().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Editar1;
    private javax.swing.JButton Excluir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tblAlunos;
    private javax.swing.JTable tblProfessores;
    // End of variables declaration//GEN-END:variables
}
