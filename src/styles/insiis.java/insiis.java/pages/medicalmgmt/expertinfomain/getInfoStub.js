//ODA Generated JavaScript Stub for ExpertInfoMainVS.java.getInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInfoStub.js"></script>
function getInfo(eimqDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eimqDTO = eimqDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/expertinfomain/GetInfoAction.do?method=getInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

