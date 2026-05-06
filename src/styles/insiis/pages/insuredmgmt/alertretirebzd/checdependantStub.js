//ODA Generated JavaScript Stub for AlertRetireVS.java.checdependant
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checdependantStub.js"></script>
function checdependant(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/alertretirebzd/ChecdependantAction.do?method=checdependant',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

