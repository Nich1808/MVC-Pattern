package view;

import model.dto.UserResponseDto;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.util.List;

public class UserView {

    private String checkNull(Object value) {
        return value == null ? "-" : value.toString();
    }

    private Table createTable() {
        return new Table(5, BorderStyle.UNICODE_BOX_DOUBLE_BORDER);
    }

    public void printUserTable(List<UserResponseDto> users) {

        Table table = createTable();

        table.addCell("NO");
        table.addCell("UUID");
        table.addCell("NAME");
        table.addCell("EMAIL");
        table.addCell("PROFILE");

        int index = 1;

        for (UserResponseDto user : users) {

            table.addCell(String.valueOf(index++));
            table.addCell(checkNull(user.uuid()));
            table.addCell(checkNull(user.name()));
            table.addCell(checkNull(user.email()));
            table.addCell(checkNull(user.profile()));
        }

        System.out.println(table.render());
    }

    public void printSingleUser(UserResponseDto user, int index) {

        Table table = createTable();

        table.addCell("NO");
        table.addCell("UUID");
        table.addCell("NAME");
        table.addCell("EMAIL");
        table.addCell("PROFILE");

        table.addCell(String.valueOf(index));
        table.addCell(checkNull(user.uuid()));
        table.addCell(checkNull(user.name()));
        table.addCell(checkNull(user.email()));
        table.addCell(checkNull(user.profile()));

        System.out.println(table.render());
    }
}