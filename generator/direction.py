from enum import Enum

class Direction(Enum):
    NORTH = (0, 1)
    NORTHWEST = (-1, 1)
    WEST = (-1, 0)
    SOUTHWEST = (-1, -1)
    SOUTH = (0, -1)
    SOUTHEAST = (1, -1)
    EAST = (1, 0)
    NORTHEAST = (1, 1)
    ZERO = (0, 0)

    def __init__(self, dx, dy):
        self.dx = 0 if dx == 0 else (1 if dx > 0 else -1)
        self.dy = 0 if dy == 0 else (1 if dy > 0 else -1)

    def is_equal(self, other):
        if other is None:
            return False
        return self.dx == other.dx and self.dy == other.dy

    def rotate_left(self):
        if self == Direction.ZERO:
            return self
        members = list(Direction)[:-1]  # exclude ZERO
        idx = members.index(self)
        return members[(idx + 1) % len(members)]

    def rotate_right(self):
        if self == Direction.ZERO:
            return self
        members = list(Direction)[:-1]  # exclude ZERO
        idx = members.index(self)
        return members[(idx - 1) % len(members)]

    def opposite(self):
        if self == Direction.ZERO:
            return self
        members = list(Direction)[:-1]  # exclude ZERO
        idx = members.index(self)
        return members[(idx + 4) % len(members)]

    @staticmethod
    def get_direction(dx, dy):
        dx = 0 if dx == 0 else (1 if dx > 0 else -1)
        dy = 0 if dy == 0 else (1 if dy > 0 else -1)
        for direction in Direction:
            if direction.dx == dx and direction.dy == dy:
                return direction
        return Direction.ZERO
    @staticmethod
    def from_string(name: str):
        try:
            return Direction[name.upper()]
        except KeyError:
            return Direction.ZERO

    def __repr__(self):
        return f"Direction.{self.name}"