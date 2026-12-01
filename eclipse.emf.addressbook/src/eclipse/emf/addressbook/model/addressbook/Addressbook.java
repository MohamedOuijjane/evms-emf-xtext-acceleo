/**
 */
package eclipse.emf.addressbook.model.addressbook;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Addressbook</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link eclipse.emf.addressbook.model.addressbook.Addressbook#getName <em>Name</em>}</li>
 *   <li>{@link eclipse.emf.addressbook.model.addressbook.Addressbook#getContains <em>Contains</em>}</li>
 * </ul>
 *
 * @see eclipse.emf.addressbook.model.addressbook.AddressbookPackage#getAddressbook()
 * @model
 * @generated
 */
public interface Addressbook extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see eclipse.emf.addressbook.model.addressbook.AddressbookPackage#getAddressbook_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link eclipse.emf.addressbook.model.addressbook.Addressbook#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Contains</b></em>' containment reference list.
	 * The list contents are of type {@link eclipse.emf.addressbook.model.addressbook.Person}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Contains</em>' containment reference list.
	 * @see eclipse.emf.addressbook.model.addressbook.AddressbookPackage#getAddressbook_Contains()
	 * @model containment="true"
	 * @generated
	 */
	EList<Person> getContains();

} // Addressbook
