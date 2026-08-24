package org.example.framework.adapters.input.stdin;

import org.example.application.ports.input.RouterViewInputPort;
import org.example.application.usecases.RouterViewUseCase;
import org.example.domain.Router;
import org.example.domain.RouterType;
import org.example.framework.adapters.output.file.RouterViewFileAdapter;

import java.util.List;

public class RouterViewCLIAdapter {

    RouterViewUseCase routerViewUseCase;

    public RouterViewCLIAdapter() {
        setAdapters();
    }

    public List<Router> obtainRelatedRouters(String type) {
        return routerViewUseCase.getRouters(
                Router.filterRouterByType(RouterType.valueOf(type))
        );
    }

    private void setAdapters() {
        routerViewUseCase = new RouterViewInputPort(RouterViewFileAdapter.getInstance());
    }
}
