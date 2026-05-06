//ODA Generated JavaScript Stub for AlertRetireVS.java.syqfcheck
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="syqfcheckStub.js"></script>
function syqfcheck(aaz159,aae030,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz159 = aaz159;
  ODA_TRANSMIT_OBJECT.aae030 = aae030;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/alertretirebzd/SyqfcheckAction.do?method=syqfcheck',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

