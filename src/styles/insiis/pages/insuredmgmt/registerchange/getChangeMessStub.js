//ODA Generated JavaScript Stub for RegisterChangeVS.java.getChangeMess
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getChangeMessStub.js"></script>
function getChangeMess(aac002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac002 = aac002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/registerchange/GetChangeMessAction.do?method=getChangeMess',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

