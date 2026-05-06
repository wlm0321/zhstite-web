//ODA Generated JavaScript Stub for NetdeclarePersonVerifyVS.java.getApplyInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getApplyInfoStub.js"></script>
function getApplyInfo(type,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.type = type;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netdeclarepersonverify/GetApplyInfoAction.do?method=getApplyInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

