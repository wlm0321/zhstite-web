//ODA Generated JavaScript Stub for NetNewAddRegverifyDDGSVS.java.getNewAddRegInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getNewAddRegInfoStub.js"></script>
function getNewAddRegInfo(aaz001,cae005,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.cae005 = cae005;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netnewaddregverifyDDGS/GetNewAddRegInfoAction.do?method=getNewAddRegInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

