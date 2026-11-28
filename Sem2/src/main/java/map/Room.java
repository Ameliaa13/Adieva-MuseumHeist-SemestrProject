package map;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Getter
public class Room {

    private final String name;
    private final int x;
    private final int y;
    private final int cols;
    private final int rows;

}
