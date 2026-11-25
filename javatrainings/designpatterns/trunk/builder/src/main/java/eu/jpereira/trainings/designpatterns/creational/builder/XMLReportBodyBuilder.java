package eu.jpereira.trainings.designpatterns.creational.builder;

import java.util.Iterator;

import eu.jpereira.trainings.designpatterns.creational.builder.model.ReportBody;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SaleEntry;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SoldItem;
import eu.jpereira.trainings.designpatterns.creational.builder.xml.XMLReportBody;

public class XMLReportBodyBuilder implements ReportBodyBuilder {

    private XMLReportBody reportBody;

    public XMLReportBodyBuilder() {
        this.reportBody = new XMLReportBody();
    }


    @Override
    public void addEntry(SaleEntry entry) {
			reportBody.putContent("<sale><customer><name>");
			reportBody.putContent(entry.getCustomer().getName());
			reportBody.putContent("</name><phone>");
			reportBody.putContent(entry.getCustomer().getPhone());
			reportBody.putContent("</phone></customer>");
			
			reportBody.putContent("<items>");
			
			Iterator<SoldItem> it = entry.getSoldItems().iterator();
			while ( it.hasNext() ) {
				SoldItem soldEntry= it.next();
				reportBody.putContent("<item><name>");
				reportBody.putContent(soldEntry.getName());
				reportBody.putContent("</name><quantity>");
				reportBody.putContent(soldEntry.getQuantity());
				reportBody.putContent("</quantity><price>");
				reportBody.putContent(soldEntry.getUnitPrice());
				reportBody.putContent("</price></item>");
			}
			reportBody.putContent("</items></sale>");
    }


    @Override
    public ReportBody build() {
        return reportBody;
    }
}