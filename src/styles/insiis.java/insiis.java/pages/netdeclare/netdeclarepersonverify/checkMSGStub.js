//ODA Generated JavaScript Stub for NetdeclarePersonVerifyVS.java.checkMSG
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkMSGStub.js"></script>
function checkMSG(data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.data = data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netdeclarepersonverify/CheckMSGAction.do?method=checkMSG',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

