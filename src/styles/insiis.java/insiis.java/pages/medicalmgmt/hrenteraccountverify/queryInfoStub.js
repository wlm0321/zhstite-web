//ODA Generated JavaScript Stub for HrEnterAccountVerifyVS.java.queryInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryInfoStub.js"></script>
function queryInfo(heDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.heDTO = heDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/hrenteraccountverify/QueryInfoAction.do?method=queryInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

