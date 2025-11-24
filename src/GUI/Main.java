package GUI;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Elements.BaseCharacter;
import Elements.Skill;
import Elements.TeamMember;
import Elements.User;
import Elements.Variants;
import Variantes.YagoBase;
import Variantes.YagoDemonio;
import Variantes.YagoTonto;

public class Main {

	public List<TeamMember> roster = new ArrayList<TeamMember>();
	public static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) { // Modularizar par aagilizar las pruebas.

		BaseCharacter yago = new YagoBase();
		// yago.addVariants(new YagoTonto(yago.getLevel()));
		subirnivel(yago);
		// yago.addVariants(new YagoDemonio(yago.getLevel()));
		subirnivel(yago);
		subirnivel(yago);
	}

	public static void subirnivel(BaseCharacter b) {
		System.out.println(b.showNextLevelUp());
		List<Variants> versions = b.getAppliedVersions();
		List<Skill> levelIOptions = versions.getLast().getSkillSelector().get(b.getLevel())
				.getOptions();
		System.out.println("Cual eliges?");
		b.unlockSkill(levelIOptions.get(sc.nextInt()));
		System.out.println(b.showSkills());
	}

	public static void menu() {
		System.out.println("---------------------------------------------------");
		System.out.println("----1--Gacha---------------------------------------------");
		System.out.println("----2--Usar Personajes---------------------------------------------");
		System.out.println("----3--Administrar Personajes---------------------------------------------");
		System.out.println("---------------------------------------------------");
	}

	public static void elegirPersonaje(User u) {
		for (int i = 0; i < u.getColection().size(); i++) {
			System.out.println(i + " : " + u.getColection().get(i));
			if (u.getTeam().contains(u.getColection().get(i))) {
				System.out.print("[Team Member]"); // Este personaje está en el equipo actual
			}
		}
	}

	public static void menuAdministracionDePersonaje(User u, TeamMember tm) {
		System.out.println("---------------------------------------------------");
		System.out.println("----1--Vender por " + (tm.getCurrentBuildInUse().getAppliedVersions().size() / 2)
				+ " AgeStones ---------------------------------------------");
		System.out.println("----2--Subir Nivel [Requiere Piedra: Tienes " + u.getAgeStones()
				+ "]---------------------------------------------");
		System.out.println("----3--Añadir Variante---------------------------------------------");
		System.out.println("---------------------------------------------------");
	}

}
