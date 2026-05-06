//ODA Generated JavaScript Stub for PasswordChangeQueryVS.java.getPswChangeInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPswChangeInfoStub.js"></script>
function getPswChangeInfo(eab001,aae135,changedate,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab001 = eab001;
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.changedate = changedate;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/passwordchangequery/GetPswChangeInfoAction.do?method=getPswChangeInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

