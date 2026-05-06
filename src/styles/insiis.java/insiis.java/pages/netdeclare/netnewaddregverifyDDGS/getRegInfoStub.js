//ODA Generated JavaScript Stub for NetNewAddRegverifyDDGSVS.java.getRegInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getRegInfoStub.js"></script>
function getRegInfo(cae001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.cae001 = cae001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netnewaddregverifyDDGS/GetRegInfoAction.do?method=getRegInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

