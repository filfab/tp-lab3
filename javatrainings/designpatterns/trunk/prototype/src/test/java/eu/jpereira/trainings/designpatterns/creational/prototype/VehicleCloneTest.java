package eu.jpereira.trainings.designpatterns.creational.prototype;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;
import org.junit.Test;

import eu.jpereira.trainings.designpatterns.creational.prototype.exception.CannotHaveZeroPartsException;
import eu.jpereira.trainings.designpatterns.creational.prototype.exception.CouldNotCloneLastObjectException;
import eu.jpereira.trainings.designpatterns.creational.prototype.exception.NeedToPackLastVehicleException;
import eu.jpereira.trainings.designpatterns.creational.prototype.exception.VehicleDoesNotHavePartsException;
import eu.jpereira.trainings.designpatterns.creational.prototype.model.Tire;
import eu.jpereira.trainings.designpatterns.creational.prototype.model.Vehicle;
import eu.jpereira.trainings.designpatterns.creational.prototype.model.VehiclePartEnumeration;
import eu.jpereira.trainings.designpatterns.creational.prototype.model.Window;

public class VehicleCloneTest {

    @Test
    public void testCloneVehicle() throws CannotHaveZeroPartsException, NeedToPackLastVehicleException, CouldNotCloneLastObjectException, CloneNotSupportedException, VehicleDoesNotHavePartsException {
        SimpleVehicleBuilder builder = new SimpleVehicleBuilder();
		Vehicle vehicle = builder.createVehicle()
                                 .with(new Tire())
                                 .times(3)
                                 .with(new Window())
                                 .packIt();

        List<VehiclePart> parts = new ArrayList<VehiclePart>();
        parts.add(new Tire());
        parts.add(new Window());

        vehicle.setParts(parts);

        Vehicle clone = vehicle.clone();

        assertNotSame(vehicle, clone);

        assertEquals(vehicle.getParts(VehiclePartEnumeration.TIRE).size(), clone.getParts(VehiclePartEnumeration.TIRE).size());

        assertNotSame(vehicle.getParts(VehiclePartEnumeration.TIRE).get(0), clone.getParts(VehiclePartEnumeration.TIRE).get(0));
        assertNotSame(vehicle.getParts(VehiclePartEnumeration.WINDOW).get(0), clone.getParts(VehiclePartEnumeration.WINDOW).get(0));
    }

}