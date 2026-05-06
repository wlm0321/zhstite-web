//ODA Generated JavaScript Stub for RuralLogoutVS.java.loadBasicMessage1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadBasicMessage1Stub.js"></script>
function loadBasicMessage1(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmgmt/rurallogout/LoadBasicMessage1Action.do?method=loadBasicMessage1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

