package GUI;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

import Elements.TeamMember;
import Elements.User;
import Elements.BaseCharacter;
import Elements.Skill;
import Elements.Variants;
import Utils.GeneralManager;
import Utils.Gacha;
import Utils.Pulleable;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import java.util.List;

public class AdministrationMainWindow {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Administración");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);

            JPanel panel = new JPanel();
            panel.setLayout(new java.awt.GridLayout(0, 1, 10, 10));

            JButton btnInicio = new JButton("Inicio");

            btnInicio.addActionListener(e -> inicio(frame));

            panel.add(btnInicio);

            frame.add(panel);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    private static void inicio(JFrame frame) {
        frame.getContentPane().removeAll(); // Clear existing components
        JPanel panel = new JPanel();
        panel.setLayout(new java.awt.GridLayout(0, 1, 10, 10));

        if (GeneralManager.getUsers().isEmpty()) {
            // If no users, create one. The crearUsuario method will handle its own UI
            // setup.
            crearUsuario(frame);
        } else {
            // If users exist, display buttons for each user
            for (User user : GeneralManager.getUsers()) {
                JButton btnUser = new JButton(user.getName());
                btnUser.addActionListener(e -> adminUser(frame, user));
                panel.add(btnUser);
            }
            // Add the panel with user buttons to the frame
            frame.add(panel);
        }

        // Revalidate and repaint the frame to show the updated content
        frame.revalidate();
        frame.repaint();
    }

    private static void crearUsuario(JFrame frame) {
        frame.getContentPane().removeAll();
        JPanel panel = new JPanel();
        panel.setLayout(new java.awt.GridLayout(0, 1, 10, 10));
        frame.add(panel);
        panel.add(new JLabel("Nombre del usuario:"));
        JTextField textField = new JTextField();
        panel.add(textField);
        JButton btnCrear = new JButton("Crear");
        btnCrear.addActionListener(e -> {
            GeneralManager.addUser(new User(textField.getText()));
            inicio(frame);
        });
        panel.add(btnCrear);
    }

    private static void adminUser(JFrame frame, User user) {
        frame.getContentPane().removeAll();
        JPanel panel = new JPanel();
        panel.setLayout(new java.awt.GridLayout(0, 1, 10, 10));

        JLabel lblUser = new JLabel("Usuario: " + user.getName() + " | Agestones: " + user.getAgeStones());
        lblUser.setHorizontalAlignment(JLabel.CENTER);
        panel.add(lblUser);

        JButton btnGacha = new JButton("Gacha");
        btnGacha.addActionListener(e -> gachaMenu(frame, user));
        panel.add(btnGacha);

        JButton btnVerEquipo = new JButton("Ver Equipo Actual");
        btnVerEquipo.addActionListener(e -> verEquipo(frame, user));
        panel.add(btnVerEquipo);

        JButton btnVerVariantes = new JButton("Ver Variantes");
        btnVerVariantes.addActionListener(e -> verVariantes(frame, user));
        panel.add(btnVerVariantes);

        JButton btnAdminPersonajes = new JButton("Administrar Personajes");
        btnAdminPersonajes.addActionListener(e -> administrarPersonajes(frame, user));
        panel.add(btnAdminPersonajes);

        JButton btnBack = new JButton("Volver");
        btnBack.addActionListener(e -> inicio(frame));
        panel.add(btnBack);

        frame.add(panel);
        frame.revalidate();
        frame.repaint();
    }

    private static void gachaMenu(JFrame frame, User user) {
        frame.getContentPane().removeAll();
        JPanel panel = new JPanel();
        panel.setLayout(new java.awt.GridLayout(0, 1, 10, 10));

        JLabel lblInfo = new JLabel("Agestones: " + user.getAgeStones());
        lblInfo.setHorizontalAlignment(JLabel.CENTER);
        panel.add(lblInfo);

        JButton btnPull = new JButton("Pull (10 Agestones)");
        btnPull.addActionListener(e -> {
            if (user.getAgeStones() >= GeneralManager.PULL_PRICE) {
                user.setAgeStones((int) (user.getAgeStones() - GeneralManager.PULL_PRICE));
                Pulleable result = Gacha.basicPull();
                handlePullResult(user, result);
                String resultName = (result instanceof BaseCharacter) ? ((BaseCharacter) result).getName()
                        : ((Variants) result).getVersionName();
                JOptionPane.showMessageDialog(frame, "Has obtenido: " + resultName + " (" + result.getRarity() + ")");
                lblInfo.setText("Agestones: " + user.getAgeStones());
            } else {
                JOptionPane.showMessageDialog(frame, "No tienes suficientes Agestones.");
            }
        });
        panel.add(btnPull);

        JButton btnMultiPull = new JButton("MultiPull (90 Agestones)");
        btnMultiPull.addActionListener(e -> {
            if (user.getAgeStones() >= GeneralManager.MULTI_PULL_PRICE) {
                user.setAgeStones((int) (user.getAgeStones() - GeneralManager.MULTI_PULL_PRICE));
                List<Pulleable> results = Gacha.multiPull(10);
                StringBuilder sb = new StringBuilder("Has obtenido:\n");
                for (Pulleable p : results) {
                    handlePullResult(user, p);
                    String pName = (p instanceof BaseCharacter) ? ((BaseCharacter) p).getName()
                            : ((Variants) p).getVersionName();
                    sb.append(pName).append(" (").append(p.getRarity()).append(")\n");
                }
                JOptionPane.showMessageDialog(frame, new JScrollPane(new javax.swing.JTextArea(sb.toString())));
                lblInfo.setText("Agestones: " + user.getAgeStones());
            } else {
                JOptionPane.showMessageDialog(frame, "No tienes suficientes Agestones.");
            }
        });
        panel.add(btnMultiPull);

        JButton btnBack = new JButton("Volver");
        btnBack.addActionListener(e -> adminUser(frame, user));
        panel.add(btnBack);

        frame.add(panel);
        frame.revalidate();
        frame.repaint();
    }

    private static void handlePullResult(User user, Pulleable result) {
        if (result instanceof BaseCharacter) {
            BaseCharacter bc = (BaseCharacter) result;
            for (TeamMember tm : user.getColection()) {
                if (tm.getName().equals(bc.getName())) {
                    tm.addCopy(bc);
                    return;
                }
            }
        } else if (result instanceof Variants) {
            user.getVariantsStorage().add((Variants) result);
        }
    }

    private static void verEquipo(JFrame frame, User user) {
        frame.getContentPane().removeAll();
        JPanel panel = new JPanel();
        panel.setLayout(new java.awt.GridLayout(0, 1, 10, 10));

        for (TeamMember member : user.getTeam()) {
            JPanel pj = new JPanel();
            pj.setBorder(javax.swing.BorderFactory.createTitledBorder(member.getName()));
            pj.setLayout(new java.awt.GridLayout(0, 1));
            pj.add(new JLabel("Nivel: " + member.getCurrentBuildInUse().getLevel()));
            pj.add(new JLabel(member.showStats().replace("\n", ", ")));
            panel.add(pj);
        }

        JButton btnBack = new JButton("Volver");
        btnBack.addActionListener(e -> adminUser(frame, user));
        panel.add(btnBack);

        frame.add(panel);
        frame.revalidate();
        frame.repaint();
    }

    private static void administrarPersonajes(JFrame frame, User user) {
        frame.getContentPane().removeAll();
        JPanel panel = new JPanel();
        panel.setLayout(new java.awt.GridLayout(0, 1, 10, 10));

        for (TeamMember tm : user.getColection()) {
            JButton btnTm = new JButton(tm.getName() + " (Copias: " + tm.getCopies().size() + ")");
            btnTm.addActionListener(e -> manageTeamMember(frame, user, tm));
            panel.add(btnTm);
        }

        JButton btnBack = new JButton("Volver");
        btnBack.addActionListener(e -> adminUser(frame, user));
        panel.add(btnBack);

        frame.add(new JScrollPane(panel));
        frame.revalidate();
        frame.repaint();
    }

    private static void verVariantes(JFrame frame, User user) {
        frame.getContentPane().removeAll();
        JPanel panel = new JPanel();
        panel.setLayout(new java.awt.GridLayout(0, 1, 10, 10));

        JLabel lblTitle = new JLabel("Variantes en Inventario");
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        panel.add(lblTitle);

        java.util.Map<String, Integer> stacked = user.getStackedUnusedVariants();
        if (stacked.isEmpty()) {
            panel.add(new JLabel("No tienes variantes en el inventario.", JLabel.CENTER));
        } else {
            for (java.util.Map.Entry<String, Integer> entry : stacked.entrySet()) {
                panel.add(new JLabel(entry.getKey() + " x" + entry.getValue(), JLabel.CENTER));
            }
        }

        JButton btnBack = new JButton("Volver");
        btnBack.addActionListener(e -> adminUser(frame, user));
        panel.add(btnBack);

        frame.add(new JScrollPane(panel));
        frame.revalidate();
        frame.repaint();
    }

    private static void manageTeamMember(JFrame frame, User user, TeamMember tm) {
        frame.getContentPane().removeAll();
        JPanel panel = new JPanel();
        panel.setLayout(new java.awt.GridLayout(0, 1, 10, 10));

        JLabel lblTitle = new JLabel("Gestionar: " + tm.getName());
        lblTitle.setHorizontalAlignment(JLabel.CENTER);
        panel.add(lblTitle);

        // Level Up Section
        JPanel pLevel = new JPanel(new java.awt.FlowLayout());
        pLevel.setBorder(javax.swing.BorderFactory.createTitledBorder("Nivel y Habilidades"));
        pLevel.add(new JLabel("Nivel Actual: " + tm.getCurrentBuildInUse().getLevel()));

        JButton btnLevelUp = new JButton("Subir Nivel (10 Agestones)");
        btnLevelUp.addActionListener(e -> {
            int cost = 10;
            if (user.getAgeStones() < cost) {
                JOptionPane.showMessageDialog(frame, "No tienes suficientes Agestones.");
                return;
            }

            List<Variants> applied = tm.getCurrentBuildInUse().getAppliedVersions();
            Variants currentVariant = applied.get(applied.size() - 1);
            if (currentVariant.getSlotInicio() < currentVariant.getSkillSelector().size()) {
                List<Skill> options = currentVariant.getSkillSelector().get(currentVariant.getSlotInicio())
                        .getOptions();
                String[] optionNames = options.stream().map(Skill::getName).toArray(String[]::new);

                int choice = JOptionPane.showOptionDialog(frame,
                        "Elige una habilidad para desbloquear:",
                        "Subir Nivel",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        optionNames,
                        optionNames[0]);

                if (choice >= 0) {
                    user.setAgeStones(user.getAgeStones() - cost);
                    tm.unlockSkill(options.get(choice));
                    manageTeamMember(frame, user, tm); // Refresh
                }
            } else {
                // No skills to unlock, just level up
                user.setAgeStones(user.getAgeStones() - cost);
                tm.levelUp();
                manageTeamMember(frame, user, tm); // Refresh
            }
        });
        pLevel.add(btnLevelUp);
        panel.add(pLevel);

        // Equip Variant Section
        JPanel pEquipVariant = new JPanel(new java.awt.FlowLayout());
        pEquipVariant.setBorder(javax.swing.BorderFactory.createTitledBorder("Equipar Variante"));

        java.util.Map<String, Integer> stackedVariants = user.getStackedUnusedVariants();
        if (!stackedVariants.isEmpty()) {
            javax.swing.JComboBox<String> cmbVariants = new javax.swing.JComboBox<>(
                    stackedVariants.keySet().toArray(new String[0]));
            pEquipVariant.add(cmbVariants);

            JButton btnEquipVariant = new JButton("Equipar");
            btnEquipVariant.addActionListener(e -> {
                String selectedName = (String) cmbVariants.getSelectedItem();
                if (selectedName != null) {
                    // Find the actual variant object
                    Variants variantToApply = null;
                    for (Variants v : user.getVariantsStorage()) {
                        if (v.getVersionName().equals(selectedName)) {
                            variantToApply = v;
                            break;
                        }
                    }

                    if (variantToApply != null) {
                        if (user.applyVariantToTeamMember(tm, variantToApply)) {
                            JOptionPane.showMessageDialog(frame, "Variante " + selectedName + " equipada!");
                            manageTeamMember(frame, user, tm);
                        } else {
                            JOptionPane.showMessageDialog(frame, "Error al equipar variante.");
                        }
                    }
                }
            });
            pEquipVariant.add(btnEquipVariant);
        } else {
            pEquipVariant.add(new JLabel("No hay variantes disponibles."));
        }
        panel.add(pEquipVariant);

        // Manage Copies Section
        JPanel pCopies = new JPanel();
        pCopies.setLayout(new java.awt.GridLayout(0, 1));
        pCopies.setBorder(javax.swing.BorderFactory.createTitledBorder("Gestionar Copias/Builds"));

        List<BaseCharacter> copies = tm.getCopies();
        for (int i = 0; i < copies.size(); i++) {
            BaseCharacter copy = copies.get(i);
            String status = (copy == tm.getCurrentBuildInUse()) ? " [EN USO]" : "";
            JPanel pCopy = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
            pCopy.add(new JLabel("Copia " + (i + 1) + status + " - Lvl " + copy.getLevel()));

            if (copy != tm.getCurrentBuildInUse()) {
                int index = i;
                JButton btnEquip = new JButton("Equipar");
                btnEquip.addActionListener(e -> {
                    tm.switchBuild(index);
                    manageTeamMember(frame, user, tm);
                });
                pCopy.add(btnEquip);

                JButton btnDelete = new JButton("Borrar (+5 Agestones)");
                btnDelete.addActionListener(e -> {
                    tm.getCopies().remove(index);
                    user.setAgeStones(user.getAgeStones() + 5);
                    manageTeamMember(frame, user, tm);
                });
                pCopy.add(btnDelete);
            }
            pCopies.add(pCopy);
        }
        panel.add(pCopies);

        JButton btnBack = new JButton("Volver");
        btnBack.addActionListener(e -> administrarPersonajes(frame, user));
        panel.add(btnBack);

        frame.add(new JScrollPane(panel));
        frame.revalidate();
        frame.repaint();
    }

}
