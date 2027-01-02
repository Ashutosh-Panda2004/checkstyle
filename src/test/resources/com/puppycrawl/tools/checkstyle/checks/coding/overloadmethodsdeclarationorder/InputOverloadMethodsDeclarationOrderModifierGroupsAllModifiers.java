/*
OverloadMethodsDeclarationOrder
modifierGroups = public, private, protected, final, native, strictfp, default
orderByIncreasingParameterCount = (default)false

*/

package com.puppycrawl.tools.checkstyle.checks.coding.overloadmethodsdeclarationorder;

public class InputOverloadMethodsDeclarationOrderModifierGroupsAllModifiers {

    static class PublicMethods {

        public void foo() {
        }

        public void foo(int i) {
        }

        void bar() {
        }

        void foo(String s) {
        }

    }

    static class PrivateMethods {

        private void foo() {
        }

        private void foo(int i) {
        }

        void bar() {
        }

        void foo(String s) {
        }

    }

    static class ProtectedMethods {

        protected void foo() {
        }

        protected void foo(int i) {
        }

        void bar() {
        }

        void foo(String s) {
        }

    }

    static class FinalMethods {

        final void foo() {
        }

        final void foo(int i) {
        }

        void bar() {
        }

        void foo(String s) {
        }

    }

    static class NativeMethods {

        native void foo();

        native void foo(int i);

        void bar() {
        }

        void foo(String s) {
        }

    }

    static class StrictfpMethods {

        strictfp void foo() {
        }

        strictfp void foo(int i) {
        }

        void bar() {
        }

        void foo(String s) {
        }

    }

    interface DefaultMethods {

        default void foo() {
        }

        default void foo(int i) {
        }

        void bar();

        void foo(String s);

    }

}
