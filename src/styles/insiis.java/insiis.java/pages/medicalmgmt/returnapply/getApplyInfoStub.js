//ODA Generated JavaScript Stub for ReturnApplyVS.java.getApplyInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getApplyInfoStub.js"></script>
function getApplyInfo(reDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.reDTO = reDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/returnapply/GetApplyInfoAction.do?method=getApplyInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

