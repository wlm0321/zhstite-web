//ODA Generated JavaScript Stub for InjMatVerifyVS.java.queryInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryInfoStub.js"></script>
function queryInfo(imDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.imDTO = imDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/injmatverify/QueryInfoAction.do?method=queryInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

