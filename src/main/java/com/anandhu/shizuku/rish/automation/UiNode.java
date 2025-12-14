package com.anandhu.shizuku.rish.automation;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import java.util.List;
import java.util.Objects;

@XmlAccessorType(XmlAccessType.FIELD)
public class UiNode {

    // Standard UI Automator attributes
    @XmlAttribute(name = "index")
    private int index;

    @XmlAttribute(name = "text")
    private String text;

    @XmlAttribute(name = "resource-id")
    private String resourceId;

    @XmlAttribute(name = "class")
    private String className;

    @XmlAttribute(name = "package")
    private String packageName;

    @XmlAttribute(name = "content-desc")
    private String contentDesc;

    @XmlAttribute(name = "checkable")
    private boolean checkable;

    @XmlAttribute(name = "checked")
    private boolean checked;

    @XmlAttribute(name = "clickable")
    private boolean clickable;

    @XmlAttribute(name = "enabled")
    private boolean enabled;

    @XmlAttribute(name = "focusable")
    private boolean focusable;

    @XmlAttribute(name = "focused")
    private boolean focused;

    @XmlAttribute(name = "scrollable")
    private boolean scrollable;

    @XmlAttribute(name = "long-clickable")
    private boolean longClickable;

    @XmlAttribute(name = "password")
    private boolean password;

    @XmlAttribute(name = "selected")
    private boolean selected;

    @XmlAttribute(name = "bounds")
    private String bounds; // Stored as String (e.g., "[0,0][1080,2200]")

    // Recursive field for child nodes
    @XmlElement(name = "node")
    private List<UiNode> children;

    // --- Getters and Setters omitted for brevity, but required ---

    public String getResourceId() {
        return resourceId;
    }

    public List<UiNode> getChildren() {
        return children;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public String getContentDesc() {
        return contentDesc;
    }

    public void setContentDesc(String contentDesc) {
        this.contentDesc = contentDesc;
    }

    public boolean isCheckable() {
        return checkable;
    }

    public void setCheckable(boolean checkable) {
        this.checkable = checkable;
    }

    public boolean isChecked() {
        return checked;
    }

    public void setChecked(boolean checked) {
        this.checked = checked;
    }

    public boolean isClickable() {
        return clickable;
    }

    public void setClickable(boolean clickable) {
        this.clickable = clickable;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isFocusable() {
        return focusable;
    }

    public void setFocusable(boolean focusable) {
        this.focusable = focusable;
    }

    public boolean isFocused() {
        return focused;
    }

    public void setFocused(boolean focused) {
        this.focused = focused;
    }

    public boolean isScrollable() {
        return scrollable;
    }

    public void setScrollable(boolean scrollable) {
        this.scrollable = scrollable;
    }

    public boolean isLongClickable() {
        return longClickable;
    }

    public void setLongClickable(boolean longClickable) {
        this.longClickable = longClickable;
    }

    public boolean isPassword() {
        return password;
    }

    public void setPassword(boolean password) {
        this.password = password;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    public String getBounds() {
        return bounds;
    }

    public void setBounds(String bounds) {
        this.bounds = bounds;
    }

    public void setChildren(List<UiNode> children) {
        this.children = children;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UiNode uiNode = (UiNode) o;
        return index == uiNode.index && checkable == uiNode.checkable && checked == uiNode.checked && clickable == uiNode.clickable && enabled == uiNode.enabled && focusable == uiNode.focusable && focused == uiNode.focused && scrollable == uiNode.scrollable && longClickable == uiNode.longClickable && password == uiNode.password && selected == uiNode.selected && Objects.equals(text, uiNode.text) && Objects.equals(resourceId, uiNode.resourceId) && Objects.equals(className, uiNode.className) && Objects.equals(packageName, uiNode.packageName) && Objects.equals(contentDesc, uiNode.contentDesc) && Objects.equals(bounds, uiNode.bounds) && Objects.equals(children, uiNode.children);
    }

    @Override
    public int hashCode() {
        return Objects.hash(index, text, resourceId, className, packageName, contentDesc, checkable, checked, clickable, enabled, focusable, focused, scrollable, longClickable, password, selected, bounds, children);
    }
}