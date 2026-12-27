package silbertinte.golem;

import net.minecraft.server.level.ServerLevel;

interface Pasiva { // lo que hace un golem despierto mientras trabaja, en cada tick
    void tick(Golem g, ServerLevel l);
}
