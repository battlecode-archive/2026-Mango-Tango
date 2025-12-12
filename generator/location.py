from direction import Direction

class Location:
    def __init__(self, x: int = 0, y: int = 0):
        self.x = x
        self.y = y

    def add(self, arg1, arg2=None):
        """  
        Java equivalent:
        - add(Direction dir)
        - add(int dx, int dy)
        """
        if isinstance(arg1, Direction):
            # add(Direction dir)
            return Location(self.x + arg1.dx, self.y + arg1.dy)
        else:
            # add(int dx, int dy)
            dx = arg1
            dy = arg2
            return Location(self.x + dx, self.y + dy)

    def direction_to(self, loc):
        return Direction.get_direction(loc.x - self.x, loc.y - self.y)

    def is_equal(self, loc):
        if loc is None:
            return False
        return self.x == loc.x and self.y == loc.y

    def distance_squared(self, loc):
        dx = self.x - loc.x
        dy = self.y - loc.y
        return dx * dx + dy * dy

    def __repr__(self):
        return f"[{self.x},{self.y}]"