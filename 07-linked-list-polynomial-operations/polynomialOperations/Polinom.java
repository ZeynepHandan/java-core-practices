package polynomialOperations;

class Node {
	int katsayi;
	int us;
	Node next;

	public Node(int katsayi, int us) {
		this.katsayi = katsayi;
		this.us = us;
		this.next = null;
	}
}

public class Polinom {
	Node head;

	public Polinom() {
		this.head = null;
	}

	public Polinom(Node head) {
		this.head = head;
	}

	public Node insertNode(int katsayi, int us) {
		Node newNode = new Node(katsayi, us);
		Node current = head;
		if (head == null || head.us > us) {
			newNode.next = head;
			head = newNode;
			return newNode;
		}
		while (current.next != null && current.next.us <= us) {
			if (current.next.us == us) {
				current.next.katsayi += katsayi;
				return current.next;
			}
			current = current.next;
		}
		newNode.next = current.next;
		current.next = newNode;
		return newNode;
	}

	public void print() {
		Node current = head;
		boolean first = true;
		while (current != null) {
			if (current.katsayi != 0) {
				if (!first) {
					System.out.print(" + ");
				}
				if (current.us == 0) {
					System.out.print(current.katsayi);
				} else if (current.katsayi == 1 && current.us == 1) {
					System.out.print("x");
				} else if (current.us == 1) {
					System.out.print(current.katsayi + "*x");
				} else if (current.katsayi == 1) {
					System.out.print("x^" + current.us);
				} else {
					System.out.print(current.katsayi + "*x^" + current.us);
				}
				first = false;
			}
			current = current.next;
		}
		System.out.println();
	}

	static Polinom add(Polinom p1, Polinom p2) {
		Polinom result = new Polinom();
		Node current1 = p1.head;
		Node current2 = p2.head;

		while (current1 != null || current2 != null) {
			int katsayi1 = (current1 != null) ? current1.katsayi : 0;
			int us1 = (current1 != null) ? current1.us : -1;
			int katsayi2 = (current2 != null) ? current2.katsayi : 0;
			int us2 = (current2 != null) ? current2.us : -1;

			if (us1 == us2) {
				result.insertNode(katsayi1 + katsayi2, us1);
				if (current1 != null)
					current1 = current1.next;
				if (current2 != null)
					current2 = current2.next;

			} else if (us1 > us2 || current2 == null) {
				result.insertNode(katsayi1, us1);
				if (current1 != null)
					current1 = current1.next;

			} else {
				result.insertNode(katsayi2, us2);
				if (current2 != null)
					current2 = current2.next;
			}
		}

		return result;
	}

	static Polinom subtract(Polinom p1, Polinom p2) {
		Polinom sonuc = new Polinom();
		Node current1 = p1.head;
		Node current2 = p2.head;

		while (current1 != null || current2 != null) {
			int katsayi1 = (current1 != null) ? current1.katsayi : 0;
			int us1 = (current1 != null) ? current1.us : -1;
			int katsayi2 = (current2 != null) ? current2.katsayi : 0;
			int us2 = (current2 != null) ? current2.us : -1;

			if (us1 == us2) {
				sonuc.insertNode(katsayi1 - katsayi2, us1);
				if (current1 != null)
					current1 = current1.next;
				if (current2 != null)
					current2 = current2.next;

			} else if (us1 > us2 || current2 == null) {
				sonuc.insertNode(katsayi1, us1);
				if (current1 != null)
					current1 = current1.next;

			} else {
				sonuc.insertNode(-katsayi2, us2);
				if (current2 != null)
					current2 = current2.next;
			}
		}
		return sonuc;
	}

	static Polinom carp(Polinom p1, Polinom p2) {
		Polinom carpma = new Polinom();
		Node current1 = p1.head;
		while (current1 != null) {
			Node current2 = p2.head;
			while (current2 != null) {
				int katsayi = current1.katsayi * current2.katsayi;
				int us = current1.us + current2.us;
				carpma.insertNode(katsayi, us);
				current2 = current2.next;
			}
			current1 = current1.next;
		}
		return carpma;
	}

	public String toString(Polinom p1, Polinom p2) {
		StringBuilder stringBuilder1 = new StringBuilder();
		StringBuilder stringBuilder2 = new StringBuilder();

		Node current1 = p1.head;
		while (current1 != null) {
			stringBuilder1.append(current1.katsayi);
			stringBuilder1.append("*x^").append(current1.us);
			if (current1.next != null) {
				stringBuilder1.append(" + ");
			}
			current1 = current1.next;
		}

		Node current2 = p2.head;
		while (current2 != null) {
			stringBuilder2.append(current2.katsayi);
			stringBuilder2.append("*x^").append(current2.us);
			if (current2.next != null) {
				stringBuilder2.append(" + ");
			}
			current2 = current2.next;
		}

		return "Polinom 1: " + stringBuilder1.toString() + "\nPolinom 2: " + stringBuilder2.toString();
	}

	public static void main(String[] args) {
		Polinom p1 = new Polinom();
		p1.insertNode(0, 4);
		p1.insertNode(1, 2);
		p1.insertNode(7, 6);
		p1.insertNode(4, 3);

		Polinom p2 = new Polinom();
		p2.insertNode(6, 3);
		p2.insertNode(3, 1);
		p2.insertNode(5, 0);
		p2.insertNode(8, 4);

		System.out.print("polinom 1:");
		p1.print();

		System.out.print("polinom 2:");
		p2.print();

		Polinom result = Polinom.add(p1, p2);
		System.out.print("toplam polinom:");
		result.print();

		Polinom sonuc = Polinom.subtract(p1, p2);
		System.out.print("çıkarma sonucu:");
		sonuc.print();

		Polinom carpma = Polinom.carp(p1, p2);
		System.out.print("çarpım polinomu:");
		carpma.print();

		Polinom mainObj = new Polinom();
		String string = mainObj.toString(p1, p2);
		System.out.print(string);

	}
}
