/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.fei.controller;

import br.edu.fei.model.Frase;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author Gustavo
 */
public class JogoController {
    
    private ArrayList<Frase> frases;
    private int indice;
    private int pontos;

    public JogoController() {

        frases = new ArrayList<>();
        indice = 0;
        pontos = 0;

        carregarFrases();
    }

    private void carregarFrases() {

        try {
            BufferedReader br = new BufferedReader(new FileReader("frases.txt"));
            String linha;
            while ((linha = br.readLine()) != null)
            {frases.add(new Frase(linha));
            }
            br.close();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao carregar frases");
        }
    }

    public String getFraseAtual() {
        if (indice < frases.size()) {
            return frases.get(indice).getTexto();
        }

        return null;
    }

    public boolean verificar(String digitada) {
        boolean correta = frases.get(indice).comparar(digitada);
        if (correta) {
            pontos++;
        }

        indice++;
        return correta;
    }
    public boolean terminou() {
        return indice >= frases.size();
    }

    public int getPontos() {

        return pontos;
    }

    private int lerRecorde() {
        File arquivo = new File("recorde.txt");

        if (!arquivo.exists()) {
            return 0;
        }

        try {

            BufferedReader br = new BufferedReader( new FileReader(arquivo));
            int recorde = Integer.parseInt(br.readLine());
            br.close();
            return recorde;

        } catch (Exception e) {
            return 0;
        }
    }
    private void salvarRecorde(int recorde) {

        try {
            BufferedWriter bw =new BufferedWriter(new FileWriter("recorde.txt"));
            bw.write(String.valueOf(recorde));
            bw.close();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao salvar recorde");
        }
    }

    public void finalizarJogo() {

        int recorde = lerRecorde();
        if (pontos > recorde) {
            recorde = pontos;
            salvarRecorde(recorde);
        }

        JOptionPane.showMessageDialog(null,
                "Fim do jogo\n" +
                "Pontuação: " + pontos +
                "\nRecorde: " + recorde);

        System.exit(0);
    }
}

