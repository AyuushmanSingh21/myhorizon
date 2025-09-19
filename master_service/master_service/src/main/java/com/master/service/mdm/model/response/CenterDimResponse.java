package com.master.service.mdm.model.response;

import lombok.*;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CenterDimResponse {
    private int centerId;
    private String centerCode;
    private String centerName;
    private int cityId;
    private String cityName;
    private String stateName;
    private String countryName;
    private int zipCode;
}