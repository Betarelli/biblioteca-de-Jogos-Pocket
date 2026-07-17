package br.com.snoosegosse.bibliotecajogos_a3;

import javax.swing.ListCellRenderer;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
/**
 *
 * @author gusta
 */


public class bibliotecaJogos extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(bibliotecaJogos.class.getName());

    private java.util.ArrayList<Jogo> listaDeJogos = new java.util.ArrayList<>();
    
    //Ajusta a lista 

    private boolean mostrandoApenasFavoritos = false;
    private boolean mostrandoListaDeDesejos = false;
    private String statusSelecionado = "Todos";
    private String plataformaSelecionada = "Todos";

    
    public bibliotecaJogos() {
        
        getContentPane().setBackground(new java.awt.Color(240, 240, 240));
        
        initComponents();

        //  Chama o DAO
        JogoDAO dao = new JogoDAO();

        // DAO vai buscar no banco
        listaDeJogos = dao.listarJogos();

        // 3. Desenha na tela
        atualizarListaDisponivel();
    }

    public void atualizarListaDisponivel() {
        jPanel1.removeAll();

        // Busca os jogos 
        String termoBusca = buscadorDeJogos.getText().toLowerCase().trim();

        for (Jogo jogo : listaDeJogos) {

            // Filtro da Busca
            if (!termoBusca.isEmpty()) {
                String nomeJogo = jogo.getNome().toLowerCase();
                if (!nomeJogo.contains(termoBusca)) {
                    continue;
                }
            }

            // Filtro dos Favoritos (Totalmente independente da busca)
            if (mostrandoApenasFavoritos && !jogo.isFavorito()) {
                continue;
            }

            //Filtro de Abas (Meus Jogos vs Desejos)
            if (mostrandoListaDeDesejos) {
                // Se eu quero ver a Lista de Desejos, escondo quem NÃO é da wishlist
                if (!jogo.isIsWishlist()) {
                    continue;
                }
            } else {
                // Se eu quero ver Meus Jogos, escondo quem É da wishlist
                if (jogo.isIsWishlist()) {
                    continue;
                }
            }

            // Se não for "Todos", filtrar pelo Status do jogo
            if (!statusSelecionado.equals("Todos")) {
                if (!jogo.getProgresso().equalsIgnoreCase(statusSelecionado)) {
                    continue; // Pula este jogo se o status não bater
                }
            }

            // Se não for "Todos", filtrar pela Plataforma do jogo
            if (!plataformaSelecionada.equals("Todos")) {
                if (!jogo.getPlataforma().equalsIgnoreCase(plataformaSelecionada)) {
                    continue; // Pula este jogo se a plataforma não bater
                }
            }

            //Se passou pelos dois filtros, desenha o card
            CardJogo card = new CardJogo();
            card.setDados(jogo, this);
            jPanel1.add(card);
        }
        
        
        
        atualizarDashboard();

        jPanel1.add(javax.swing.Box.createVerticalGlue());
        jPanel1.revalidate();
        jPanel1.repaint();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        popupOrganizar = new javax.swing.JPopupMenu();
        itemAZ = new javax.swing.JRadioButtonMenuItem();
        itemZA = new javax.swing.JRadioButtonMenuItem();
        itemNaoIniciado = new javax.swing.JRadioButtonMenuItem();
        itemJogando = new javax.swing.JRadioButtonMenuItem();
        itemFinalizado = new javax.swing.JRadioButtonMenuItem();
        ItemTodosStatus = new javax.swing.JRadioButtonMenuItem();
        itemNintendo = new javax.swing.JRadioButtonMenuItem();
        itemPc = new javax.swing.JRadioButtonMenuItem();
        itemPlaystation = new javax.swing.JRadioButtonMenuItem();
        itemXbox = new javax.swing.JRadioButtonMenuItem();
        itemTodosPlataforma = new javax.swing.JRadioButtonMenuItem();
        buttonGroup1 = new javax.swing.ButtonGroup();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        buttonGroup2 = new javax.swing.ButtonGroup();
        jSeparator2 = new javax.swing.JPopupMenu.Separator();
        buttonGroup3 = new javax.swing.ButtonGroup();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        buscadorDeJogos = new javax.swing.JTextField();
        menuLateral = new javax.swing.JPanel();
        btnMeusjogos = new javax.swing.JButton();
        btnDesejo = new javax.swing.JButton();
        btnFavoritos = new javax.swing.JButton();
        btnOrganizar = new javax.swing.JButton();
        btnCadjogos = new javax.swing.JButton();
        btnCreditos = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        lblNumTotal = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblNumFinalizados = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        lblNumDesejos = new javax.swing.JLabel();

        buttonGroup1.add(itemAZ);
        itemAZ.setSelected(true);
        itemAZ.setText("A-Z");
        itemAZ.addActionListener(this::itemAZActionPerformed);
        popupOrganizar.add(itemAZ);

        buttonGroup1.add(itemZA);
        itemZA.setText("Z-A");
        itemZA.addActionListener(this::itemZAActionPerformed);
        popupOrganizar.add(itemZA);

        buttonGroup2.add(itemNaoIniciado);
        itemNaoIniciado.setText("Não Iniciado");
        itemNaoIniciado.addActionListener(this::itemNaoIniciadoActionPerformed);
        popupOrganizar.add(itemNaoIniciado);

        buttonGroup2.add(itemJogando);
        itemJogando.setText("Jogando");
        itemJogando.addActionListener(this::itemJogandoActionPerformed);
        popupOrganizar.add(itemJogando);

        buttonGroup2.add(itemFinalizado);
        itemFinalizado.setSelected(true);
        itemFinalizado.setText("Finalizado");
        itemFinalizado.addActionListener(this::itemFinalizadoActionPerformed);
        popupOrganizar.add(itemFinalizado);

        buttonGroup2.add(ItemTodosStatus);
        ItemTodosStatus.setText("Todos");
        ItemTodosStatus.addActionListener(this::ItemTodosStatusActionPerformed);
        popupOrganizar.add(ItemTodosStatus);

        buttonGroup3.add(itemNintendo);
        itemNintendo.setText("Nintendo");
        itemNintendo.addActionListener(this::itemNintendoActionPerformed);
        popupOrganizar.add(itemNintendo);

        buttonGroup3.add(itemPc);
        itemPc.setText("PC");
        itemPc.addActionListener(this::itemPcActionPerformed);
        popupOrganizar.add(itemPc);

        buttonGroup3.add(itemPlaystation);
        itemPlaystation.setText("Playstation");
        itemPlaystation.addActionListener(this::itemPlaystationActionPerformed);
        popupOrganizar.add(itemPlaystation);

        buttonGroup3.add(itemXbox);
        itemXbox.setSelected(true);
        itemXbox.setText("Xbox");
        itemXbox.addActionListener(this::itemXboxActionPerformed);
        popupOrganizar.add(itemXbox);

        buttonGroup3.add(itemTodosPlataforma);
        itemTodosPlataforma.setText("Todos");
        itemTodosPlataforma.addActionListener(this::itemTodosPlataformaActionPerformed);
        popupOrganizar.add(itemTodosPlataforma);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Biblioteca de jogos Pocket");
        setBackground(new java.awt.Color(0, 0, 102));
        setResizable(false);

        jScrollPane1.setForeground(new java.awt.Color(240, 240, 240));
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        jPanel1.setLayout(new javax.swing.BoxLayout(jPanel1, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane1.setViewportView(jPanel1);

        buscadorDeJogos.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        buscadorDeJogos.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                buscadorDeJogosKeyReleased(evt);
            }
        });

        menuLateral.setBackground(new java.awt.Color(0, 51, 102));
        menuLateral.setForeground(new java.awt.Color(0, 51, 102));
        menuLateral.setToolTipText("");
        menuLateral.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        btnMeusjogos.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        btnMeusjogos.setForeground(new java.awt.Color(0, 0, 0));
        btnMeusjogos.setText("Meus jogos");
        btnMeusjogos.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 2));
        btnMeusjogos.setBorderPainted(false);
        btnMeusjogos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnMeusjogos.addActionListener(this::btnMeusjogosActionPerformed);

        btnDesejo.setBackground(new java.awt.Color(153, 153, 153));
        btnDesejo.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        btnDesejo.setForeground(new java.awt.Color(0, 0, 0));
        btnDesejo.setText("Lista de desejos");
        btnDesejo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnDesejo.addActionListener(this::btnDesejoActionPerformed);

        btnFavoritos.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        btnFavoritos.setForeground(new java.awt.Color(0, 0, 0));
        btnFavoritos.setText("Favoritos");
        btnFavoritos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnFavoritos.addActionListener(this::btnFavoritosActionPerformed);

        btnOrganizar.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        btnOrganizar.setForeground(new java.awt.Color(0, 0, 0));
        btnOrganizar.setText("Organizar");
        btnOrganizar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnOrganizar.addActionListener(this::btnOrganizarActionPerformed);

        btnCadjogos.setBackground(new java.awt.Color(0, 102, 0));
        btnCadjogos.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        btnCadjogos.setForeground(new java.awt.Color(255, 255, 255));
        btnCadjogos.setText("Cadastrar Jogos");
        btnCadjogos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCadjogos.addActionListener(this::btnCadjogosActionPerformed);

        btnCreditos.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        btnCreditos.setForeground(new java.awt.Color(0, 0, 0));
        btnCreditos.setText("Créditos");
        btnCreditos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCreditos.addActionListener(this::btnCreditosActionPerformed);

        javax.swing.GroupLayout menuLateralLayout = new javax.swing.GroupLayout(menuLateral);
        menuLateral.setLayout(menuLateralLayout);
        menuLateralLayout.setHorizontalGroup(
            menuLateralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, menuLateralLayout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addGroup(menuLateralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnCreditos, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadjogos, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnOrganizar, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFavoritos, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDesejo, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnMeusjogos, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
        );
        menuLateralLayout.setVerticalGroup(
            menuLateralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(menuLateralLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(btnMeusjogos, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(btnDesejo, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(90, 90, 90)
                .addComponent(btnFavoritos, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(btnOrganizar, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(90, 90, 90)
                .addComponent(btnCadjogos, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnCreditos, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
        );

        jLabel1.setFont(new java.awt.Font("Verdana", 1, 14)); // NOI18N
        jLabel1.setText("Buscar jogo");

        lblNumTotal.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        lblNumTotal.setText("00000");

        jLabel3.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        jLabel3.setText("Total de jogos:");

        jLabel4.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        jLabel4.setText("Jogos finalizados:");

        lblNumFinalizados.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        lblNumFinalizados.setText("00000");

        jLabel6.setFont(new java.awt.Font("Verdana", 0, 12)); // NOI18N
        jLabel6.setText("Lista de desejos:");

        lblNumDesejos.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N
        lblNumDesejos.setText("0000");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(menuLateral, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(buscadorDeJogos, javax.swing.GroupLayout.DEFAULT_SIZE, 499, Short.MAX_VALUE))
                            .addComponent(jScrollPane1)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblNumTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(jLabel4)
                        .addGap(18, 18, 18)
                        .addComponent(lblNumFinalizados, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(25, 25, 25)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblNumDesejos, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(24, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNumTotal)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(lblNumFinalizados)
                    .addComponent(jLabel6)
                    .addComponent(lblNumDesejos))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(buscadorDeJogos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 640, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
            .addComponent(menuLateral, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnMeusjogosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMeusjogosActionPerformed
       
        // Mostra somente os MEUS JOGOS
        
        mostrandoListaDeDesejos = false;

        btnMeusjogos.setBackground(new javax.swing.JButton().getBackground());
        btnDesejo.setBackground(new java.awt.Color(153, 153, 153));

        atualizarListaDisponivel();
    }//GEN-LAST:event_btnMeusjogosActionPerformed

    private void btnCreditosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreditosActionPerformed
        // MOSTRA CRÉDITOS
        
        CreditosPopUp cred = new CreditosPopUp(this, true);
        cred.setLocationRelativeTo(this);
        cred.setVisible(true);
    }//GEN-LAST:event_btnCreditosActionPerformed

    private void btnCadjogosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadjogosActionPerformed

        CadastroPopUp telaCad = new CadastroPopUp(this, true);
        telaCad.setLocationRelativeTo(this); // Centraliza o popup na tela
        telaCad.setVisible(true);

        if (telaCad.jogoCadastrado != null) {
            // Chama o  DAO e manda ele salvar no MySQL
            JogoDAO dao = new JogoDAO();
            dao.cadastrar(telaCad.jogoCadastrado);

            // Continua o fluxo normal: adiciona na lista visual e atualiza a tela
            listaDeJogos.add(telaCad.jogoCadastrado);
            atualizarListaDisponivel();
        }
    }//GEN-LAST:event_btnCadjogosActionPerformed

    private void btnOrganizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrganizarActionPerformed
        popupOrganizar.show(btnOrganizar, 0, btnOrganizar.getHeight());
    }//GEN-LAST:event_btnOrganizarActionPerformed

    private void btnFavoritosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFavoritosActionPerformed
        
        // Mostra somente os favoritos
       
        
        mostrandoApenasFavoritos = !mostrandoApenasFavoritos;

        if (mostrandoApenasFavoritos) {
            btnFavoritos.setBackground(new java.awt.Color(210, 105, 30));
            btnFavoritos.setForeground(new java.awt.Color(255, 255, 255));
            btnFavoritos.setText("Mostrando Favoritos");
        } else {
            btnFavoritos.setBackground(new javax.swing.JButton().getBackground());
            btnFavoritos.setForeground(new java.awt.Color(0, 0, 0));
            btnFavoritos.setText("Favoritos");
        }

        atualizarListaDisponivel();
    }//GEN-LAST:event_btnFavoritosActionPerformed

    private void btnDesejoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDesejoActionPerformed
       
// Mostra lista de desejos
        
        mostrandoListaDeDesejos = true;

        btnDesejo.setBackground(new javax.swing.JButton().getBackground());
        btnMeusjogos.setBackground(new java.awt.Color(153, 153, 153));

        atualizarListaDisponivel();
    }//GEN-LAST:event_btnDesejoActionPerformed

    private void buscadorDeJogosKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_buscadorDeJogosKeyReleased

        atualizarListaDisponivel();
    }//GEN-LAST:event_buscadorDeJogosKeyReleased

    private void itemZAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemZAActionPerformed
        java.util.Collections.sort(listaDeJogos, (j1, j2) -> j2.getNome().compareToIgnoreCase(j1.getNome()));
        atualizarListaDisponivel();

    }//GEN-LAST:event_itemZAActionPerformed

    private void itemAZActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemAZActionPerformed
        // Inverte a comparação (j2 comparado com j1) para ordenar de Z a A
        java.util.Collections.sort(listaDeJogos, (j1, j2) -> j1.getNome().compareToIgnoreCase(j2.getNome()));

        // Atualiza a tela
        atualizarListaDisponivel();
    }//GEN-LAST:event_itemAZActionPerformed

    private void ItemTodosStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ItemTodosStatusActionPerformed
        // TODO add your handling code here:
        statusSelecionado = "Todos";
        atualizarListaDisponivel();
    }//GEN-LAST:event_ItemTodosStatusActionPerformed

    private void itemTodosPlataformaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemTodosPlataformaActionPerformed
        // TODO add your handling code here:
        plataformaSelecionada = "Todos";
        atualizarListaDisponivel();
    }//GEN-LAST:event_itemTodosPlataformaActionPerformed

    private void itemNaoIniciadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemNaoIniciadoActionPerformed
        statusSelecionado = "Não Iniciado";
        atualizarListaDisponivel();
    }//GEN-LAST:event_itemNaoIniciadoActionPerformed

    private void itemJogandoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemJogandoActionPerformed
        // TODO add your handling code here:
        statusSelecionado = "Jogando";
        atualizarListaDisponivel();
    }//GEN-LAST:event_itemJogandoActionPerformed

    private void itemFinalizadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemFinalizadoActionPerformed
        // TODO add your handling code here:
        statusSelecionado = "Finalizado";
        atualizarListaDisponivel();
    }//GEN-LAST:event_itemFinalizadoActionPerformed

    private void itemNintendoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemNintendoActionPerformed
        // TODO add your handling code here:
        plataformaSelecionada = "Nintendo";
        atualizarListaDisponivel();
    }//GEN-LAST:event_itemNintendoActionPerformed

    private void itemPcActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemPcActionPerformed
        // TODO add your handling code here:
        plataformaSelecionada = "PC";
        atualizarListaDisponivel();
    }//GEN-LAST:event_itemPcActionPerformed

    private void itemPlaystationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemPlaystationActionPerformed
        // TODO add your handling code here:
        plataformaSelecionada = "Playstation";
        atualizarListaDisponivel();
    }//GEN-LAST:event_itemPlaystationActionPerformed

    private void itemXboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemXboxActionPerformed
        // TODO add your handling code here:
        plataformaSelecionada = "Xbox";
        atualizarListaDisponivel();
    }//GEN-LAST:event_itemXboxActionPerformed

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
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new bibliotecaJogos().setVisible(true));
    }

    public void deletarJogo(Jogo jogoParaDeletar) {
            //Chama o DAO para deletar o jogo do MySQL usando o ID
        JogoDAO dao = new JogoDAO();
        dao.excluir(jogoParaDeletar.getId());

        //Remove da lista visual do Java
        listaDeJogos.remove(jogoParaDeletar);

        //Atualiza a tela para o card sumir
        atualizarListaDisponivel();

        javax.swing.JOptionPane.showMessageDialog(this, "Jogo removido com sucesso!", "Sucesso", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    
    //ATUALIZA O DASHBOARD
    
    private void atualizarDashboard() {
        int total = 0;
        int finalizados = 0;
        int desejos = 0;

        for (Jogo jogo : listaDeJogos) {

            if (!jogo.isIsWishlist()) {
                total++;

                if ("Finalizado".equals(jogo.getProgresso())) {
                    finalizados++;
                }
            } else {

                desejos++;
            }
        }
        
        lblNumTotal.setText(String.valueOf(total));
        lblNumFinalizados.setText(String.valueOf(finalizados));
        lblNumDesejos.setText(String.valueOf(desejos));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButtonMenuItem ItemTodosStatus;
    private javax.swing.JButton btnCadjogos;
    private javax.swing.JButton btnCreditos;
    private javax.swing.JButton btnDesejo;
    private javax.swing.JButton btnFavoritos;
    private javax.swing.JButton btnMeusjogos;
    private javax.swing.JButton btnOrganizar;
    private javax.swing.JTextField buscadorDeJogos;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.JRadioButtonMenuItem itemAZ;
    private javax.swing.JRadioButtonMenuItem itemFinalizado;
    private javax.swing.JRadioButtonMenuItem itemJogando;
    private javax.swing.JRadioButtonMenuItem itemNaoIniciado;
    private javax.swing.JRadioButtonMenuItem itemNintendo;
    private javax.swing.JRadioButtonMenuItem itemPc;
    private javax.swing.JRadioButtonMenuItem itemPlaystation;
    private javax.swing.JRadioButtonMenuItem itemTodosPlataforma;
    private javax.swing.JRadioButtonMenuItem itemXbox;
    private javax.swing.JRadioButtonMenuItem itemZA;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JPopupMenu.Separator jSeparator2;
    private javax.swing.JLabel lblNumDesejos;
    private javax.swing.JLabel lblNumFinalizados;
    private javax.swing.JLabel lblNumTotal;
    private javax.swing.JPanel menuLateral;
    private javax.swing.JPopupMenu popupOrganizar;
    // End of variables declaration//GEN-END:variables
}
