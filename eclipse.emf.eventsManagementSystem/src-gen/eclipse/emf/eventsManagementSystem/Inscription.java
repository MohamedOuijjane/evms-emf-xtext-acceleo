/**
 */
package eclipse.emf.eventsManagementSystem;

import java.util.Date;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Inscription</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link eclipse.emf.eventsManagementSystem.Inscription#getId <em>Id</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.Inscription#getDate <em>Date</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.Inscription#getStatus <em>Status</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.Inscription#getParticipant <em>Participant</em>}</li>
 * </ul>
 *
 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getInscription()
 * @model
 * @generated
 */
public interface Inscription extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(int)
	 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getInscription_Id()
	 * @model
	 * @generated
	 */
	int getId();

	/**
	 * Sets the value of the '{@link eclipse.emf.eventsManagementSystem.Inscription#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(int value);

	/**
	 * Returns the value of the '<em><b>Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Date</em>' attribute.
	 * @see #setDate(Date)
	 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getInscription_Date()
	 * @model
	 * @generated
	 */
	Date getDate();

	/**
	 * Sets the value of the '{@link eclipse.emf.eventsManagementSystem.Inscription#getDate <em>Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Date</em>' attribute.
	 * @see #getDate()
	 * @generated
	 */
	void setDate(Date value);

	/**
	 * Returns the value of the '<em><b>Status</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Status</em>' attribute.
	 * @see #setStatus(String)
	 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getInscription_Status()
	 * @model
	 * @generated
	 */
	String getStatus();

	/**
	 * Sets the value of the '{@link eclipse.emf.eventsManagementSystem.Inscription#getStatus <em>Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Status</em>' attribute.
	 * @see #getStatus()
	 * @generated
	 */
	void setStatus(String value);

	/**
	 * Returns the value of the '<em><b>Participant</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Participant</em>' containment reference.
	 * @see #setParticipant(Participant)
	 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getInscription_Participant()
	 * @model containment="true"
	 * @generated
	 */
	Participant getParticipant();

	/**
	 * Sets the value of the '{@link eclipse.emf.eventsManagementSystem.Inscription#getParticipant <em>Participant</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Participant</em>' containment reference.
	 * @see #getParticipant()
	 * @generated
	 */
	void setParticipant(Participant value);

} // Inscription
