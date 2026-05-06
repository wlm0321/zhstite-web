//ODA Generated JavaScript Stub for FinanceInterfaceMaintenanceVS.java.queryAd05
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryAd05Stub.js"></script>
function queryAd05(ead002,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead002 = ead002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/financeinterfacemaintenance/QueryAd05Action.do?method=queryAd05',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

