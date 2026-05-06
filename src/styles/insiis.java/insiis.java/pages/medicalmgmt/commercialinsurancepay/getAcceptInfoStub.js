//ODA Generated JavaScript Stub for ComInsPayVS.java.getAcceptInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAcceptInfoStub.js"></script>
function getAcceptInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/commercialinsurancepay/GetAcceptInfoAction.do?method=getAcceptInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

