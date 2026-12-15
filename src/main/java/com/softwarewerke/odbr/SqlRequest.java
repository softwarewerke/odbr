package com.softwarewerke.odbr;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@ApiModel
public class SqlRequest {

    @ApiModelProperty(example = "[\"select 1\"]", required = true)
    private List<String> statements;
}
