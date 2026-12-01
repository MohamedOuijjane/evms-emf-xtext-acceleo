/**
 */
package eclipse.emf.eventsManagementSystem;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Person</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link eclipse.emf.eventsManagementSystem.Person#getId <em>Id</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.Person#getFName <em>FName</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.Person#getLName <em>LName</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.Person#getEmail <em>Email</em>}</li>
 * </ul>
 *
 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getPerson()
 * @model abstract="true"
 * @generated
 */
public interface Person extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(int)
	 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getPerson_Id()
	 * @model
	 * @generated
	 */
	int getId();

	/**
	 * Sets the value of the '{@link eclipse.emf.eventsManagementSystem.Person#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(int value);

	/**
	 * Returns the value of the '<em><b>FName</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>FName</em>' attribute.
	 * @see #setFName(String)
	 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getPerson_FName()
	 * @model
	 * @generated
	 */
	String getFName();

	/**
	 * Sets the value of the '{@link eclipse.emf.eventsManagementSystem.Person#getFName <em>FName</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>FName</em>' attribute.
	 * @see #getFName()
	 * @generated
	 */
	void setFName(String value);

	/**
	 * Returns the value of the '<em><b>LName</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>LName</em>' attribute.
	 * @see #setLName(String)
	 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getPerson_LName()
	 * @model
	 * @generated
	 */
	String getLName();

	/**
	 * Sets the value of the '{@link eclipse.emf.eventsManagementSystem.Person#getLName <em>LName</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>LName</em>' attribute.
	 * @see #getLName()
	 * @generated
	 */
	void setLName(String value);

	/**
	 * Returns the value of the '<em><b>Email</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Email</em>' attribute.
	 * @see #setEmail(String)
	 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getPerson_Email()
	 * @model
	 * @generated
	 */
	String getEmail();

	/**
	 * Sets the value of the '{@link eclipse.emf.eventsManagementSystem.Person#getEmail <em>Email</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Email</em>' attribute.
	 * @see #getEmail()
	 * @generated
	 */
	void setEmail(String value);

} // Person
