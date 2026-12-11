package com.sda.dentalclinic.configuration.dto;

import com.sda.dentalclinic.configuration.model.USState;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateStatesRequest {

    private List<USState> states;

    private USState defaultState;
}