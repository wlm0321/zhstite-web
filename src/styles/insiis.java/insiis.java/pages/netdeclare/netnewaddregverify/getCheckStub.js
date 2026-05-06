//ODA Generated JavaScript Stub for NetNewAddRegVerifyVS.java.getCheck
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCheckStub.js"></script>
function getCheck(gridData,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.gridData = gridData;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netnewaddregverify/GetCheckAction.do?method=getCheck',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

