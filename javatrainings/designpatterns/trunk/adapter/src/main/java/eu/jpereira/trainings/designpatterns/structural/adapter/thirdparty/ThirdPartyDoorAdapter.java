package eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty;

import eu.jpereira.trainings.designpatterns.structural.adapter.exceptions.CodeMismatchException;
import eu.jpereira.trainings.designpatterns.structural.adapter.exceptions.IncorrectDoorCodeException;
import eu.jpereira.trainings.designpatterns.structural.adapter.model.Door;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.CannotChangeCodeForUnlockedDoor;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.CannotChangeStateOfLockedDoor;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.CannotUnlockDoorException;


public class ThirdPartyDoorAdapter extends ThirdPartyDoor implements Door {

    @Override
	public void open(String code) throws IncorrectDoorCodeException {
        try {
            unlock(code);
            setState(DoorState.OPEN);
        } catch (CannotUnlockDoorException e) {
            throw new IncorrectDoorCodeException();
        } catch (CannotChangeStateOfLockedDoor ignored) {}
    }


	@Override
	public void close() {
        try {
            setState(DoorState.CLOSED);
            lock();
        } catch (CannotChangeStateOfLockedDoor ignored) {}
    }


    @Override
	public boolean isOpen() {
        return this.getState() == DoorState.OPEN;
    }


    @Override
	public void changeCode(String oldCode, String newCode, String newCodeConfirmation) throws IncorrectDoorCodeException, CodeMismatchException {
        if (newCode.equals(newCodeConfirmation)) {
            try {
                boolean wasLocked = this.getLockStatus() == LockStatus.LOCKED;
                this.unlock(oldCode);
                this.setNewLockCode(newCode);
                if (wasLocked) { this.lock(); } 
            } catch (CannotUnlockDoorException e) {
                throw new IncorrectDoorCodeException();
            } catch (CannotChangeCodeForUnlockedDoor ignored) {}
		} else {
			throw new CodeMismatchException();
		}
    }

    
    @Override
	public boolean testCode(String code) {
        try {
            this.unlock(code);
            this.lock();
            return true;
        } catch (CannotUnlockDoorException e) {
            return false;
        }
    }

}
