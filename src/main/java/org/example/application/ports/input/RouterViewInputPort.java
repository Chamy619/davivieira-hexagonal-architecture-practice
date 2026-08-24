package org.example.application.ports.input;

import org.example.application.ports.output.RouterViewOutputPort;
import org.example.application.usecases.RouterViewUseCase;
import org.example.domain.Router;

import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;

public class RouterViewInputPort implements RouterViewUseCase {

    private RouterViewOutputPort routerListOutputPort;

    public RouterViewInputPort(RouterViewOutputPort routerListOutputPort) {
        this.routerListOutputPort = routerListOutputPort;
    }

    @Override
    public List<Router> getRouters(Predicate<Router> predicate) {
        List<Router> routers = routerListOutputPort.fetchRouters();
        return Router.retrieveRouter(routers, predicate);
    }
}
