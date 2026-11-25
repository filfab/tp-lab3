package eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty;

import eu.jpereira.trainings.designpatterns.structural.adapter.exceptions.CodeMismatchException;
import eu.jpereira.trainings.designpatterns.structural.adapter.exceptions.IncorrectDoorCodeException;
import eu.jpereira.trainings.designpatterns.structural.adapter.model.Door;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.CannotChangeCodeForUnlockedDoor;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.CannotChangeStateOfLockedDoor;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.CannotUnlockDoorException;

public class ThirdPartyDoorObjectAdapter implements Door {
    private final ThirdPartyDoor door = new ThirdPartyDoor();

    @Override
	public void open(String code) throws IncorrectDoorCodeException {
        try {
            door.unlock(code);
            door.setState(ThirdPartyDoor.DoorState.OPEN);
        } catch (CannotUnlockDoorException e) {
            throw new IncorrectDoorCodeException();
        } catch (CannotChangeStateOfLockedDoor ignored) {}
    }


	@Override
	public void close() {
        try {
            door.setState(ThirdPartyDoor.DoorState.CLOSED);
            door.lock();
        } catch (CannotChangeStateOfLockedDoor ignored) {}
    }


    @Override
	public boolean isOpen() {
        return door.getState() == ThirdPartyDoor.DoorState.OPEN;
    }


    @Override
	public void changeCode(String oldCode, String newCode, String newCodeConfirmation) throws IncorrectDoorCodeException, CodeMismatchException {
        if (newCode.equals(newCodeConfirmation)) {
            try {
                boolean wasLocked = door.getLockStatus() == ThirdPartyDoor.LockStatus.LOCKED;
                door.unlock(oldCode);
                door.setNewLockCode(newCode);
                if (wasLocked) { door.lock(); } 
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
            door.unlock(code);
            door.lock();
            return true;
        } catch (CannotUnlockDoorException e) {
            return false;
        }
    }
    
}