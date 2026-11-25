package eu.jpereira.trainings.designpatterns.creational.builder;

import java.util.Iterator;

import eu.jpereira.trainings.designpatterns.creational.builder.model.ReportBody;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SaleEntry;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SoldItem;

public class HTMLReportBodyBuilder implements ReportBodyBuilder {

    private HTMLReportBody reportBody;

    public HTMLReportBodyBuilder() {
        this.reportBody = new HTMLReportBody();
    }


    @Override
    public void addEntry(SaleEntry entry) {
			reportBody.putContent("<span class=\"customerName\">");
			reportBody.putContent(entry.getCustomer().getName());
			reportBody.putContent("</span><span class=\"customerPhone\">");
			reportBody.putContent(entry.getCustomer().getPhone());
			reportBody.putContent("</span>");
			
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
			reportBody.putContent("</items>");
    }


    @Override
    public ReportBody build() {
        return reportBody;
    }
}