/**
 */
package eclipse.emf.eventsManagementSystem.impl;

import eclipse.emf.eventsManagementSystem.Person;
import eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Person</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link eclipse.emf.eventsManagementSystem.impl.PersonImpl#getId <em>Id</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.impl.PersonImpl#getFName <em>FName</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.impl.PersonImpl#getLName <em>LName</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.impl.PersonImpl#getEmail <em>Email</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class PersonImpl extends MinimalEObjectImpl.Container implements Person {
	/**
	 * The default value of the '{@link #getId() <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getId()
	 * @generated
	 * @ordered
	 */
	protected static final int ID_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getId() <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getId()
	 * @generated
	 * @ordered
	 */
	protected int id = ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getFName() <em>FName</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFName()
	 * @generated
	 * @ordered
	 */
	protected static final String FNAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getFName() <em>FName</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFName()
	 * @generated
	 * @ordered
	 */
	protected String fName = FNAME_EDEFAULT;

	/**
	 * The default value of the '{@link #getLName() <em>LName</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLName()
	 * @generated
	 * @ordered
	 */
	protected static final String LNAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getLName() <em>LName</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLName()
	 * @generated
	 * @ordered
	 */
	protected String lName = LNAME_EDEFAULT;

	/**
	 * The default value of the '{@link #getEmail() <em>Email</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEmail()
	 * @generated
	 * @ordered
	 */
	protected static final String EMAIL_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getEmail() <em>Email</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEmail()
	 * @generated
	 * @ordered
	 */
	protected String email = EMAIL_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected PersonImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return EventsManagementSystemPackage.Literals.PERSON;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getId() {
		return id;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setId(int newId) {
		int oldId = id;
		id = newId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EventsManagementSystemPackage.PERSON__ID, oldId, id));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getFName() {
		return fName;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFName(String newFName) {
		String oldFName = fName;
		fName = newFName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EventsManagementSystemPackage.PERSON__FNAME, oldFName,
					fName));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLName() {
		return lName;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLName(String newLName) {
		String oldLName = lName;
		lName = newLName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EventsManagementSystemPackage.PERSON__LNAME, oldLName,
					lName));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getEmail() {
		return email;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEmail(String newEmail) {
		String oldEmail = email;
		email = newEmail;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EventsManagementSystemPackage.PERSON__EMAIL, oldEmail,
					email));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case EventsManagementSystemPackage.PERSON__ID:
			return getId();
		case EventsManagementSystemPackage.PERSON__FNAME:
			return getFName();
		case EventsManagementSystemPackage.PERSON__LNAME:
			return getLName();
		case EventsManagementSystemPackage.PERSON__EMAIL:
			return getEmail();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case EventsManagementSystemPackage.PERSON__ID:
			setId((Integer) newValue);
			return;
		case EventsManagementSystemPackage.PERSON__FNAME:
			setFName((String) newValue);
			return;
		case EventsManagementSystemPackage.PERSON__LNAME:
			setLName((String) newValue);
			return;
		case EventsManagementSystemPackage.PERSON__EMAIL:
			setEmail((String) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case EventsManagementSystemPackage.PERSON__ID:
			setId(ID_EDEFAULT);
			return;
		case EventsManagementSystemPackage.PERSON__FNAME:
			setFName(FNAME_EDEFAULT);
			return;
		case EventsManagementSystemPackage.PERSON__LNAME:
			setLName(LNAME_EDEFAULT);
			return;
		case EventsManagementSystemPackage.PERSON__EMAIL:
			setEmail(EMAIL_EDEFAULT);
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case EventsManagementSystemPackage.PERSON__ID:
			return id != ID_EDEFAULT;
		case EventsManagementSystemPackage.PERSON__FNAME:
			return FNAME_EDEFAULT == null ? fName != null : !FNAME_EDEFAULT.equals(fName);
		case EventsManagementSystemPackage.PERSON__LNAME:
			return LNAME_EDEFAULT == null ? lName != null : !LNAME_EDEFAULT.equals(lName);
		case EventsManagementSystemPackage.PERSON__EMAIL:
			return EMAIL_EDEFAULT == null ? email != null : !EMAIL_EDEFAULT.equals(email);
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (id: ");
		result.append(id);
		result.append(", fName: ");
		result.append(fName);
		result.append(", lName: ");
		result.append(lName);
		result.append(", email: ");
		result.append(email);
		result.append(')');
		return result.toString();
	}

} //PersonImpl
