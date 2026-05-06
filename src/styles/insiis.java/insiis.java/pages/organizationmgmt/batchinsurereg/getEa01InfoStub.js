//ODA Generated JavaScript Stub for BatchInsureRegVS.java.getEa01Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEa01InfoStub.js"></script>
function getEa01Info(aab019,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab019 = aab019;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/batchinsurereg/GetEa01InfoAction.do?method=getEa01Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

