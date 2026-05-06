//ODA Generated JavaScript Stub for VerifyEspeciallyVS.java.getInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInfoStub.js"></script>
function getInfo(vedto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.vedto = vedto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/verifyespecially/GetInfoAction.do?method=getInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

