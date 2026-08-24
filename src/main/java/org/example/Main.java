package org.example;

import org.example.framework.adapters.input.stdin.RouterViewCLIAdapter;

public class Main {
    public static void main(String[] args) {
        RouterViewCLIAdapter cli = new RouterViewCLIAdapter();
        String type = "EDGE";
        System.out.println(cli.obtainRelatedRouters(type));
    }
}