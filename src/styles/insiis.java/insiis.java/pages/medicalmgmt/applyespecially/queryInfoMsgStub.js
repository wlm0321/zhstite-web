//ODA Generated JavaScript Stub for ApplyEspeciallyVerifyVS.java.queryInfoMsg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryInfoMsgStub.js"></script>
function queryInfoMsg(aqDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aqDTO = aqDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/applyespeciallyverify/QueryInfoMsgAction.do?method=queryInfoMsg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

