package GUI;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Elements.BaseCharacter;
import Elements.Skill;
import Elements.TeamMember;
import Variantes.YagoBase;
import Variantes.YagoDemonio;
import Variantes.YagoTonto;

public class Main {

	public List<TeamMember> roster = new ArrayList<TeamMember>();

	public static void main(String[] args) { // Modularizar par aagilizar las pruebas.

		BaseCharacter yago = new YagoBase();
		yago.addVariants(new YagoTonto(yago.getLevel()));
		System.out.println(yago.showSkills());
		System.out.println(yago.showNextLevelUp());
		List<Skill> levelIOptions = yago.getAppliedVersions().getLast().getSkillSelector().get(yago.getLevel())
				.getOptions();
		System.out.println("Cual eliges?");
		Scanner sc = new Scanner(System.in);
		yago.unlockSkill(levelIOptions.get(sc.nextInt()));
		yago.addVariants(new YagoDemonio(yago.getLevel()));
		System.out.println(yago.showSkills());
		yago.levelUp();
		System.out.println(yago.getLevel());

	}

	public static void menu() {

	}

}
