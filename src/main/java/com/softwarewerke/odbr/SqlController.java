package com.softwarewerke.odbr;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;

@RestController
public class SqlController {

    private final SqlService sqlService;

    public SqlController(SqlService sqlService) {
        this.sqlService = sqlService;
    }

    @RequestMapping(value = "/sql", method = RequestMethod.POST)
    public SqlResponse sql(@RequestBody SqlRequest sqlRequest) throws SQLException {

        return sqlService.execute(sqlRequest.getStatements());
    }
}
