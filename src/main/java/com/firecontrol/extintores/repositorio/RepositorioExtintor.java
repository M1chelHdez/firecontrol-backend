package com.firecontrol.extintores.repositorio;
import org.springframework.data.jpa.repository.JpaRepository;

import com.firecontrol.extintores.entidad.Extintor;
public interface RepositorioExtintor extends JpaRepository<Extintor, Long> {}
