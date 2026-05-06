//ODA Generated JavaScript Stub for DiseaseMgmtVS.java.findEspecialInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findEspecialInfoStub.js"></script>
function findEspecialInfo(aka035,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aka035 = aka035;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/diseasemgmt/FindEspecialInfoAction.do?method=findEspecialInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

