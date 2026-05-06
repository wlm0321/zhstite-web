//ODA Generated JavaScript Stub for InspectRegVS.java.getNoAccount
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getNoAccountStub.js"></script>
function getNoAccount(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/inspectreg/GetNoAccountAction.do?method=getNoAccount',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

