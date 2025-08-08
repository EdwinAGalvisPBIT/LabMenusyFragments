package com.example.labmenusyfragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MascotaFragment extends Fragment {

    private RecyclerView rvMascotas;
    private ArrayList<Mascota> listaMascotas;
    private MascotaAdapter mascotaAdapter;

    public MascotaFragment() {
        // Constructor vacío requerido
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        // Inflar el layout del fragmento
        View view = inflater.inflate(R.layout.fragment_mascota, container, false);

        // Referenciar el RecyclerView
        rvMascotas = view.findViewById(R.id.rvMascotas);
        rvMascotas.setLayoutManager(new LinearLayoutManager(getContext()));
        rvMascotas.setHasFixedSize(true); // Mejora rendimiento si no cambia tamaño

        // Inicializar lista de mascotas
        listaMascotas = obtenerMascotas();

        // Configurar adaptador
        mascotaAdapter = new MascotaAdapter(listaMascotas);
        rvMascotas.setAdapter(mascotaAdapter);

        return view;
    }

    private ArrayList<Mascota> obtenerMascotas() {
        ArrayList<Mascota> mascotas = new ArrayList<>();
        mascotas.add(new Mascota(R.drawable.firulais, "Firulais", 5));
        mascotas.add(new Mascota(R.drawable.cindy, "Catty", 3));
        mascotas.add(new Mascota(R.drawable.allan, "Allan", 7));
        mascotas.add(new Mascota(R.drawable.gotti, "Gotti", 2));
        return mascotas;
    }
}

//REVISADO OK

