package com.anandhu.shizuku.rish.automation;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import java.util.Objects;

@XmlRootElement(name = "hierarchy")
@XmlAccessorType(XmlAccessType.FIELD)
public class HierarchyBean {

	@XmlAttribute(name = "rotation")
	private int rotation;

	// The hierarchy usually contains a single top-level node
	@XmlElement(name = "node")
	private UiNode node;

	// Getters and Setters
	public int getRotation() {
		return rotation;
	}

	public void setRotation(int rotation) {
		this.rotation = rotation;
	}

	public UiNode getNode() {
		return node;
	}

	public void setNode(UiNode node) {
		this.node = node;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		HierarchyBean that = (HierarchyBean) o;
		return rotation == that.rotation && Objects.equals(node, that.node);
	}

	@Override
	public int hashCode() {
		return Objects.hash(rotation, node);
	}
}