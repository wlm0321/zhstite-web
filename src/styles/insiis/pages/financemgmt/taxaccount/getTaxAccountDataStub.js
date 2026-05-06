//ODA Generated JavaScript Stub for TaxAccountVS.java.getTaxAccountData
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getTaxAccountDataStub.js"></script>
function getTaxAccountData(aaz001,aac001,aae140,begin_time,end_time,ead136,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.begin_time = begin_time;
  ODA_TRANSMIT_OBJECT.end_time = end_time;
  ODA_TRANSMIT_OBJECT.ead136 = ead136;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/taxaccount/GetTaxAccountDataAction.do?method=getTaxAccountData',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

