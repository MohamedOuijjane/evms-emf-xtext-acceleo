/**
 */
package eclipse.emf.eventsManagementSystem;

import java.util.Date;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Event</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link eclipse.emf.eventsManagementSystem.Event#getId <em>Id</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.Event#getTitle <em>Title</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.Event#getDesc <em>Desc</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.Event#getStartDate <em>Start Date</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.Event#getEndDate <em>End Date</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.Event#getInscriptions <em>Inscriptions</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.Event#getPlace <em>Place</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.Event#getTeacher <em>Teacher</em>}</li>
 * </ul>
 *
 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getEvent()
 * @model
 * @generated
 */
public interface Event extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(int)
	 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getEvent_Id()
	 * @model
	 * @generated
	 */
	int getId();

	/**
	 * Sets the value of the '{@link eclipse.emf.eventsManagementSystem.Event#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(int value);

	/**
	 * Returns the value of the '<em><b>Title</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Title</em>' attribute.
	 * @see #setTitle(String)
	 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getEvent_Title()
	 * @model
	 * @generated
	 */
	String getTitle();

	/**
	 * Sets the value of the '{@link eclipse.emf.eventsManagementSystem.Event#getTitle <em>Title</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Title</em>' attribute.
	 * @see #getTitle()
	 * @generated
	 */
	void setTitle(String value);

	/**
	 * Returns the value of the '<em><b>Desc</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Desc</em>' attribute.
	 * @see #setDesc(String)
	 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getEvent_Desc()
	 * @model
	 * @generated
	 */
	String getDesc();

	/**
	 * Sets the value of the '{@link eclipse.emf.eventsManagementSystem.Event#getDesc <em>Desc</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Desc</em>' attribute.
	 * @see #getDesc()
	 * @generated
	 */
	void setDesc(String value);

	/**
	 * Returns the value of the '<em><b>Start Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Start Date</em>' attribute.
	 * @see #setStartDate(Date)
	 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getEvent_StartDate()
	 * @model
	 * @generated
	 */
	Date getStartDate();

	/**
	 * Sets the value of the '{@link eclipse.emf.eventsManagementSystem.Event#getStartDate <em>Start Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Start Date</em>' attribute.
	 * @see #getStartDate()
	 * @generated
	 */
	void setStartDate(Date value);

	/**
	 * Returns the value of the '<em><b>End Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>End Date</em>' attribute.
	 * @see #setEndDate(Date)
	 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getEvent_EndDate()
	 * @model
	 * @generated
	 */
	Date getEndDate();

	/**
	 * Sets the value of the '{@link eclipse.emf.eventsManagementSystem.Event#getEndDate <em>End Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>End Date</em>' attribute.
	 * @see #getEndDate()
	 * @generated
	 */
	void setEndDate(Date value);

	/**
	 * Returns the value of the '<em><b>Inscriptions</b></em>' containment reference list.
	 * The list contents are of type {@link eclipse.emf.eventsManagementSystem.Inscription}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Inscriptions</em>' containment reference list.
	 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getEvent_Inscriptions()
	 * @model containment="true"
	 * @generated
	 */
	EList<Inscription> getInscriptions();

	/**
	 * Returns the value of the '<em><b>Teacher</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Teacher</em>' containment reference.
	 * @see #setTeacher(Teacher)
	 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getEvent_Teacher()
	 * @model containment="true"
	 * @generated
	 */
	Teacher getTeacher();

	/**
	 * Sets the value of the '{@link eclipse.emf.eventsManagementSystem.Event#getTeacher <em>Teacher</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Teacher</em>' containment reference.
	 * @see #getTeacher()
	 * @generated
	 */
	void setTeacher(Teacher value);

	/**
	 * Returns the value of the '<em><b>Place</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Place</em>' containment reference.
	 * @see #setPlace(Place)
	 * @see eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage#getEvent_Place()
	 * @model containment="true"
	 * @generated
	 */
	Place getPlace();

	/**
	 * Sets the value of the '{@link eclipse.emf.eventsManagementSystem.Event#getPlace <em>Place</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Place</em>' containment reference.
	 * @see #getPlace()
	 * @generated
	 */
	void setPlace(Place value);

} // Event
