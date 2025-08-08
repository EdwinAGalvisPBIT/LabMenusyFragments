package com.example.labmenusyfragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.mikhaellopez.circularimageview.CircularImageView;

import java.util.ArrayList;
import java.util.List;

public class PerfilFragment extends Fragment {

    private RecyclerView rvFotosPerfil;
    private CircularImageView imgPerfil;
    private TextView tvNombrePerfil;

    public PerfilFragment() {
        // Constructor vacío obligatorio
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_perfil, container, false);

        // Referencias UI
        rvFotosPerfil = view.findViewById(R.id.rvFotosPerfil);
        imgPerfil = view.findViewById(R.id.imgPerfil);
        tvNombrePerfil = view.findViewById(R.id.tvNombrePerfil);

        // Configurar perfil
        tvNombrePerfil.setText("Ronny");
        imgPerfil.setImageResource(R.drawable.perfil); // Imagen de perfil

        // Configurar RecyclerView
        rvFotosPerfil.setLayoutManager(new GridLayoutManager(getContext(), 3));
        rvFotosPerfil.setHasFixedSize(true); // Mejor rendimiento

        // Adaptador con datos dummy
        PerfilAdaptador adaptador = new PerfilAdaptador(generarFotosDummy());
        rvFotosPerfil.setAdapter(adaptador);

        return view;
    }

    private List<FotoMascota> generarFotosDummy() {
        List<FotoMascota> fotos = new ArrayList<>();
        fotos.add(new FotoMascota(R.drawable.allan, 5));
        fotos.add(new FotoMascota(R.drawable.betto, 3));
        fotos.add(new FotoMascota(R.drawable.cindy, 8));
        fotos.add(new FotoMascota(R.drawable.diego, 2));
        fotos.add(new FotoMascota(R.drawable.einstein, 10));
        fotos.add(new FotoMascota(R.drawable.firulais, 1));
        return fotos;
    }
}

