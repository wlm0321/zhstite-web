//ODA Generated JavaScript Stub for NetAddRegVerifyVS.java.getAddRegInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAddRegInfoStub.js"></script>
function getAddRegInfo(aac001,cae005,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.cae005 = cae005;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netaddregverify/GetAddRegInfoAction.do?method=getAddRegInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

