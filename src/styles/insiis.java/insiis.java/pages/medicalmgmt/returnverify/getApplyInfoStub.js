//ODA Generated JavaScript Stub for ReturnVerifyVS.java.getApplyInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getApplyInfoStub.js"></script>
function getApplyInfo(rvDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.rvDTO = rvDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/returnverify/GetApplyInfoAction.do?method=getApplyInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

