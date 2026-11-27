package com.rlcars.physics;

import java.util.List;

/** Interface mínima do mundo, para a física ser testável sem Minecraft. */
public interface PhysicsWorld {
    /** Acrescenta a {@code out} todas as caixas de colisão (AABB absolutas {minX,minY,minZ,maxX,maxY,maxZ}) perto de {@code center}. */
    void boxes(V3 center, double radius, List<double[]> out);

    /** Falso se o chunk ainda não está carregado (a física pára nesse caso). */
    boolean loaded(V3 p);

    /** Verdadeiro se este ponto está em cima de um "boost pad". */
    default boolean boostPad(V3 p) { return false; }
}
