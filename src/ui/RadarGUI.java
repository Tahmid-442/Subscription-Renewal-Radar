package ui;

import model.AnnualPlan;
import model.BillingPlan;
import service.RadarService;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.time.LocalDate;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class RadarGUI extends JFrame {
    private final RadarService service;
    private final JTextField providerField = new JTextField(12);
    private final JTextField costField = new JTextField(6);
    private final JCheckBox annualBox = new JCheckBox("Annual");
    private final JTextArea output = new JTextArea(10, 42);
    private final JLabel burnLabel = new JLabel("Monthly burn: $0.00");

    public RadarGUI(RadarService service) {
        super("Subscription & Renewal Radar");
        this.service = service;
        output.setEditable(false);

        JButton addBtn = new JButton("Add");
        addBtn.addActionListener(e -> addPlan());

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Service:"));
        top.add(providerField);
        top.add(new JLabel("Cost:"));
        top.add(costField);
        top.add(annualBox);
        top.add(addBtn);

        setLayout(new BorderLayout(6, 6));
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(output), BorderLayout.CENTER);
        add(burnLabel, BorderLayout.SOUTH);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
    }

    private void addPlan() {
        String provider = providerField.getText().trim();
        double cost = Double.parseDouble(costField.getText().trim());
        LocalDate today = LocalDate.now();

        BillingPlan plan = annualBox.isSelected()
                ? new AnnualPlan(provider, cost, today)
                : new BillingPlan(provider, cost, today);

        service.add(plan);
        refresh();
    }

    private void refresh() {
        StringBuilder sb = new StringBuilder();
        for (BillingPlan plan : service.getAll()) {
            String cycle = (plan instanceof AnnualPlan) ? "Annual" : "Monthly";
            sb.append(plan.getProvider())
              .append(" | ").append(cycle)
              .append(" | $").append(String.format("%.2f", plan.getCost()))
              .append(" | Renews: ").append(plan.getNextRenewal())
              .append("\n");
        }
        output.setText(sb.toString());
        burnLabel.setText(String.format("Monthly burn: $%.2f", service.monthlyBurn()));
    }
}
