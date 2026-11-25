package eu.jpereira.trainings.designpatterns.creational.builder;

import java.util.Iterator;

import eu.jpereira.trainings.designpatterns.creational.builder.json.JSONReportBody;
import eu.jpereira.trainings.designpatterns.creational.builder.model.ReportBody;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SaleEntry;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SoldItem;

public class JSONReportBodyBuilder implements ReportBodyBuilder {

    private JSONReportBody reportBody;

    public JSONReportBodyBuilder() {
        this.reportBody = new JSONReportBody();
    }

    @Override
    public void addEntry(SaleEntry entry) {
			//Add customer info
			reportBody.addContent("sale:{customer:{");
			reportBody.addContent("name:\"");
			reportBody.addContent(entry.getCustomer().getName());
			reportBody.addContent("\",phone:\"");
			reportBody.addContent(entry.getCustomer().getPhone());
			reportBody.addContent("\"}");
			//add array of items
			reportBody.addContent(",items:[");
			Iterator<SoldItem> it = entry.getSoldItems().iterator();
			while ( it.hasNext() ) {
				SoldItem item = it.next();
				reportBody.addContent("{name:\"");
				reportBody.addContent(item.getName());
				reportBody.addContent("\",quantity:");
				reportBody.addContent(String.valueOf(item.getQuantity()));
				reportBody.addContent(",price:");
				reportBody.addContent(String.valueOf(item.getUnitPrice()));
				reportBody.addContent("}");
				if ( it.hasNext() ) {
					reportBody.addContent(",");
				}
				
			}
			reportBody.addContent("]}");
    }


    @Override
    public ReportBody build() {
        return reportBody;
    }
}