//ODA Generated JavaScript Stub for NetNewAddRegVerifyVS.java.getAab301Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAab301InfoStub.js"></script>
function getAab301Info(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netnewaddregverify/GetAab301InfoAction.do?method=getAab301Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

