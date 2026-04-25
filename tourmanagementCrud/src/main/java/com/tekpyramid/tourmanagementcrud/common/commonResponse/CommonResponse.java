package com.tekpyramid.tourmanagementcrud.common.commonResponse;

import lombok.AllArgsConstructor;
import lombok.Data;


@AllArgsConstructor
@Data
public class CommonResponse {
    boolean Error;
    String message;
    Object data;

}
