//ODA Generated JavaScript Stub for TerminateRegVS.java.checkOrgPersonType
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkOrgPersonTypeStub.js"></script>
function checkOrgPersonType(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/terminatereg/CheckOrgPersonTypeAction.do?method=checkOrgPersonType',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

