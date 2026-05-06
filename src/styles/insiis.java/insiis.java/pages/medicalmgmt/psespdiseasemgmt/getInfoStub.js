//ODA Generated JavaScript Stub for PsEspDiseaseMgmtVS.java.getInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInfoStub.js"></script>
function getInfo(edcDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.edcDTO = edcDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/psespdiseasemgmt/GetInfoAction.do?method=getInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

