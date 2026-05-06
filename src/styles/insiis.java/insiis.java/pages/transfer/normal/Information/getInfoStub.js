//ODA Generated JavaScript Stub for InformationComfirmVS.java.getInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInfoStub.js"></script>
function getInfo(aae135,aae270,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.aae270 = aae270;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/Information/GetInfoAction.do?method=getInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

