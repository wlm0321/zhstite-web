//ODA Generated JavaScript Stub for AlertRetireVS.java.checkDoubleDown
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkDoubleDownStub.js"></script>
function checkDoubleDown(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/alertretirebzd/CheckDoubleDownAction.do?method=checkDoubleDown',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

