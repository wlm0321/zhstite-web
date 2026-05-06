//ODA Generated JavaScript Stub for AlertRetireVS.java.checkcxjb
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkcxjbStub.js"></script>
function checkcxjb(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/alertretirebzd/CheckcxjbAction.do?method=checkcxjb',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

