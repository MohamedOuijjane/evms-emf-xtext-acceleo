/**
 */
package eclipse.emf.eventsManagementSystem.impl;

import eclipse.emf.eventsManagementSystem.Event;
import eclipse.emf.eventsManagementSystem.Inscription;
import eclipse.emf.eventsManagementSystem.Place;
import eclipse.emf.eventsManagementSystem.EventsManagementSystemPackage;
import eclipse.emf.eventsManagementSystem.Teacher;

import java.util.Collection;
import java.util.Date;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Event</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link eclipse.emf.eventsManagementSystem.impl.EventImpl#getId <em>Id</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.impl.EventImpl#getTitle <em>Title</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.impl.EventImpl#getDesc <em>Desc</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.impl.EventImpl#getStartDate <em>Start Date</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.impl.EventImpl#getEndDate <em>End Date</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.impl.EventImpl#getInscriptions <em>Inscriptions</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.impl.EventImpl#getPlace <em>Place</em>}</li>
 *   <li>{@link eclipse.emf.eventsManagementSystem.impl.EventImpl#getTeacher <em>Teacher</em>}</li>
 * </ul>
 *
 * @generated
 */
public class EventImpl extends MinimalEObjectImpl.Container implements Event {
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
	 * The default value of the '{@link #getTitle() <em>Title</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTitle()
	 * @generated
	 * @ordered
	 */
	protected static final String TITLE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getTitle() <em>Title</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTitle()
	 * @generated
	 * @ordered
	 */
	protected String title = TITLE_EDEFAULT;

	/**
	 * The default value of the '{@link #getDesc() <em>Desc</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDesc()
	 * @generated
	 * @ordered
	 */
	protected static final String DESC_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getDesc() <em>Desc</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDesc()
	 * @generated
	 * @ordered
	 */
	protected String desc = DESC_EDEFAULT;

	/**
	 * The default value of the '{@link #getStartDate() <em>Start Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStartDate()
	 * @generated
	 * @ordered
	 */
	protected static final Date START_DATE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getStartDate() <em>Start Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStartDate()
	 * @generated
	 * @ordered
	 */
	protected Date startDate = START_DATE_EDEFAULT;

	/**
	 * The default value of the '{@link #getEndDate() <em>End Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEndDate()
	 * @generated
	 * @ordered
	 */
	protected static final Date END_DATE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getEndDate() <em>End Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEndDate()
	 * @generated
	 * @ordered
	 */
	protected Date endDate = END_DATE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getInscriptions() <em>Inscriptions</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInscriptions()
	 * @generated
	 * @ordered
	 */
	protected EList<Inscription> inscriptions;

	/**
	 * The cached value of the '{@link #getPlace() <em>Place</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPlace()
	 * @generated
	 * @ordered
	 */
	protected Place place;

	/**
	 * The cached value of the '{@link #getTeacher() <em>Teacher</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTeacher()
	 * @generated
	 * @ordered
	 */
	protected Teacher teacher;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EventImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return EventsManagementSystemPackage.Literals.EVENT;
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
			eNotify(new ENotificationImpl(this, Notification.SET, EventsManagementSystemPackage.EVENT__ID, oldId, id));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getTitle() {
		return title;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTitle(String newTitle) {
		String oldTitle = title;
		title = newTitle;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EventsManagementSystemPackage.EVENT__TITLE, oldTitle,
					title));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getDesc() {
		return desc;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDesc(String newDesc) {
		String oldDesc = desc;
		desc = newDesc;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EventsManagementSystemPackage.EVENT__DESC, oldDesc,
					desc));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Date getStartDate() {
		return startDate;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setStartDate(Date newStartDate) {
		Date oldStartDate = startDate;
		startDate = newStartDate;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EventsManagementSystemPackage.EVENT__START_DATE,
					oldStartDate, startDate));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Date getEndDate() {
		return endDate;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEndDate(Date newEndDate) {
		Date oldEndDate = endDate;
		endDate = newEndDate;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EventsManagementSystemPackage.EVENT__END_DATE,
					oldEndDate, endDate));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Inscription> getInscriptions() {
		if (inscriptions == null) {
			inscriptions = new EObjectContainmentEList<Inscription>(Inscription.class, this,
					EventsManagementSystemPackage.EVENT__INSCRIPTIONS);
		}
		return inscriptions;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Teacher getTeacher() {
		return teacher;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetTeacher(Teacher newTeacher, NotificationChain msgs) {
		Teacher oldTeacher = teacher;
		teacher = newTeacher;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					EventsManagementSystemPackage.EVENT__TEACHER, oldTeacher, newTeacher);
			if (msgs == null)
				msgs = notification;
			else
				msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTeacher(Teacher newTeacher) {
		if (newTeacher != teacher) {
			NotificationChain msgs = null;
			if (teacher != null)
				msgs = ((InternalEObject) teacher).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - EventsManagementSystemPackage.EVENT__TEACHER, null, msgs);
			if (newTeacher != null)
				msgs = ((InternalEObject) newTeacher).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - EventsManagementSystemPackage.EVENT__TEACHER, null, msgs);
			msgs = basicSetTeacher(newTeacher, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EventsManagementSystemPackage.EVENT__TEACHER,
					newTeacher, newTeacher));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Place getPlace() {
		return place;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetPlace(Place newPlace, NotificationChain msgs) {
		Place oldPlace = place;
		place = newPlace;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					EventsManagementSystemPackage.EVENT__PLACE, oldPlace, newPlace);
			if (msgs == null)
				msgs = notification;
			else
				msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPlace(Place newPlace) {
		if (newPlace != place) {
			NotificationChain msgs = null;
			if (place != null)
				msgs = ((InternalEObject) place).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - EventsManagementSystemPackage.EVENT__PLACE, null, msgs);
			if (newPlace != null)
				msgs = ((InternalEObject) newPlace).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - EventsManagementSystemPackage.EVENT__PLACE, null, msgs);
			msgs = basicSetPlace(newPlace, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, EventsManagementSystemPackage.EVENT__PLACE, newPlace,
					newPlace));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case EventsManagementSystemPackage.EVENT__INSCRIPTIONS:
			return ((InternalEList<?>) getInscriptions()).basicRemove(otherEnd, msgs);
		case EventsManagementSystemPackage.EVENT__PLACE:
			return basicSetPlace(null, msgs);
		case EventsManagementSystemPackage.EVENT__TEACHER:
			return basicSetTeacher(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case EventsManagementSystemPackage.EVENT__ID:
			return getId();
		case EventsManagementSystemPackage.EVENT__TITLE:
			return getTitle();
		case EventsManagementSystemPackage.EVENT__DESC:
			return getDesc();
		case EventsManagementSystemPackage.EVENT__START_DATE:
			return getStartDate();
		case EventsManagementSystemPackage.EVENT__END_DATE:
			return getEndDate();
		case EventsManagementSystemPackage.EVENT__INSCRIPTIONS:
			return getInscriptions();
		case EventsManagementSystemPackage.EVENT__PLACE:
			return getPlace();
		case EventsManagementSystemPackage.EVENT__TEACHER:
			return getTeacher();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case EventsManagementSystemPackage.EVENT__ID:
			setId((Integer) newValue);
			return;
		case EventsManagementSystemPackage.EVENT__TITLE:
			setTitle((String) newValue);
			return;
		case EventsManagementSystemPackage.EVENT__DESC:
			setDesc((String) newValue);
			return;
		case EventsManagementSystemPackage.EVENT__START_DATE:
			setStartDate((Date) newValue);
			return;
		case EventsManagementSystemPackage.EVENT__END_DATE:
			setEndDate((Date) newValue);
			return;
		case EventsManagementSystemPackage.EVENT__INSCRIPTIONS:
			getInscriptions().clear();
			getInscriptions().addAll((Collection<? extends Inscription>) newValue);
			return;
		case EventsManagementSystemPackage.EVENT__PLACE:
			setPlace((Place) newValue);
			return;
		case EventsManagementSystemPackage.EVENT__TEACHER:
			setTeacher((Teacher) newValue);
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
		case EventsManagementSystemPackage.EVENT__ID:
			setId(ID_EDEFAULT);
			return;
		case EventsManagementSystemPackage.EVENT__TITLE:
			setTitle(TITLE_EDEFAULT);
			return;
		case EventsManagementSystemPackage.EVENT__DESC:
			setDesc(DESC_EDEFAULT);
			return;
		case EventsManagementSystemPackage.EVENT__START_DATE:
			setStartDate(START_DATE_EDEFAULT);
			return;
		case EventsManagementSystemPackage.EVENT__END_DATE:
			setEndDate(END_DATE_EDEFAULT);
			return;
		case EventsManagementSystemPackage.EVENT__INSCRIPTIONS:
			getInscriptions().clear();
			return;
		case EventsManagementSystemPackage.EVENT__PLACE:
			setPlace((Place) null);
			return;
		case EventsManagementSystemPackage.EVENT__TEACHER:
			setTeacher((Teacher) null);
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
		case EventsManagementSystemPackage.EVENT__ID:
			return id != ID_EDEFAULT;
		case EventsManagementSystemPackage.EVENT__TITLE:
			return TITLE_EDEFAULT == null ? title != null : !TITLE_EDEFAULT.equals(title);
		case EventsManagementSystemPackage.EVENT__DESC:
			return DESC_EDEFAULT == null ? desc != null : !DESC_EDEFAULT.equals(desc);
		case EventsManagementSystemPackage.EVENT__START_DATE:
			return START_DATE_EDEFAULT == null ? startDate != null : !START_DATE_EDEFAULT.equals(startDate);
		case EventsManagementSystemPackage.EVENT__END_DATE:
			return END_DATE_EDEFAULT == null ? endDate != null : !END_DATE_EDEFAULT.equals(endDate);
		case EventsManagementSystemPackage.EVENT__INSCRIPTIONS:
			return inscriptions != null && !inscriptions.isEmpty();
		case EventsManagementSystemPackage.EVENT__PLACE:
			return place != null;
		case EventsManagementSystemPackage.EVENT__TEACHER:
			return teacher != null;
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
		result.append(", title: ");
		result.append(title);
		result.append(", desc: ");
		result.append(desc);
		result.append(", startDate: ");
		result.append(startDate);
		result.append(", endDate: ");
		result.append(endDate);
		result.append(')');
		return result.toString();
	}

} //EventImpl
