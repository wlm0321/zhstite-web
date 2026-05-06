//ODA Generated JavaScript Stub for FinanceInterfaceMaintenanceVS.java.load
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadStub.js"></script>
function load(ead002,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead002 = ead002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/financeinterfacemaintenance/LoadAction.do?method=load',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

