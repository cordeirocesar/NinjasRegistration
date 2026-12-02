package com.cesarcordeiro.NinjasRegistration.ninjas;

import com.cesarcordeiro.NinjasRegistration.missions.MissionsModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NinjaDTO {

    private Long id;
    private String name;
    private String email;
    private int age;
    private String rank;
    private MissionsModel mission;


}


