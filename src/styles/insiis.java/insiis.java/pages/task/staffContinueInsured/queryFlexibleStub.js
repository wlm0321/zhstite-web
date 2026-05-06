//ODA Generated JavaScript Stub for GinsengProtectRegistrationVS.java.queryFlexible
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryFlexibleStub.js"></script>
function queryFlexible(type,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.type = type;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/task/ginsengprotectregistration/QueryFlexibleAction.do?method=queryFlexible',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

