package com.elitediary;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Consumer;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import net.runelite.client.ui.PluginPanel;

final class EliteDiaryPanel extends PluginPanel
{
	private final JLabel level = new JLabel("Log in to choose a level.");
	private final JLabel diary = new JLabel(" ");
	private final JLabel task = new JLabel(" ");
	private final JLabel note = new JLabel(" ");
	private final Set<JCheckBox> boxes = new LinkedHashSet<>();
	private boolean updating;

	EliteDiaryPanel(Set<String> selected, Consumer<Set<String>> onSelection, Runnable onAnother)
	{
		setLayout(new BorderLayout());
		JPanel body = new JPanel();
		body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
		body.setBorder(new EmptyBorder(8, 8, 8, 8));

		JLabel heading = new JLabel("Diaries");
		heading.setAlignmentX(LEFT_ALIGNMENT);
		body.add(heading);
		JLabel hint = new JLabel("<html>Tick the diaries to use. Untick all of them to pick any skill.</html>");
		hint.setAlignmentX(LEFT_ALIGNMENT);
		body.add(hint);
		body.add(Box.createVerticalStrut(6));

		boolean all = selected == null;
		for (String name : DiaryTasks.names())
		{
			JCheckBox box = new JCheckBox(name, all || selected.contains(name));
			box.setAlignmentX(LEFT_ALIGNMENT);
			box.addActionListener(event ->
			{
				if (!updating)
				{
					onSelection.accept(selection());
				}
			});
			boxes.add(box);
			body.add(box);
		}

		body.add(Box.createVerticalStrut(8));
		for (JLabel label : new JLabel[] {level, diary, task, note})
		{
			label.setAlignmentX(LEFT_ALIGNMENT);
			body.add(label);
		}

		JButton another = new JButton("Another level");
		another.setAlignmentX(LEFT_ALIGNMENT);
		another.setMaximumSize(new Dimension(Integer.MAX_VALUE, another.getPreferredSize().height));
		another.addActionListener(event -> onAnother.run());
		body.add(another);

		add(body, BorderLayout.NORTH);
	}

	Set<String> selection()
	{
		Set<String> selected = new HashSet<>();
		for (JCheckBox box : boxes)
		{
			if (box.isSelected())
			{
				selected.add(box.getText());
			}
		}
		return selected;
	}

	void showAssignment(Assignment assignment)
	{
		if (assignment == null)
		{
			level.setText("Nothing left to level.");
			diary.setText(" ");
			task.setText(" ");
			note.setText(" ");
			return;
		}
		level.setText(assignment.skill.getName() + " " + assignment.from + " → " + assignment.to);
		diary.setText(assignment.diary.isEmpty() ? "No diary" : assignment.diary);
		task.setText("<html>" + assignment.task + "</html>");
		note.setText(assignment.boostable ? " " : "Cannot be boosted.");
	}

	void showLoggedOut()
	{
		level.setText("Log in to choose a level.");
		diary.setText(" ");
		task.setText(" ");
		note.setText(" ");
	}
}
