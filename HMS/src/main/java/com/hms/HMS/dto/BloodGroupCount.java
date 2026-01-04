package com.hms.HMS.dto;

import com.hms.HMS.type.BloodGroupType;
import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BloodGroupCount {

    private BloodGroupType bloodGroupType;
    private Long count;
}
