//ODA Generated JavaScript Stub for RuralMedQueryVS.java.getPoliceData
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPoliceDataStub.js"></script>
function getPoliceData(aae135,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/ruralmedquery/GetPoliceDataAction.do?method=getPoliceData',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

