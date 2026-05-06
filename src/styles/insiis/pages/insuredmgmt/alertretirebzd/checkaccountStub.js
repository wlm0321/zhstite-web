//ODA Generated JavaScript Stub for AlertRetireVS.java.checkaccount
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkaccountStub.js"></script>
function checkaccount(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/alertretirebzd/CheckaccountAction.do?method=checkaccount',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

