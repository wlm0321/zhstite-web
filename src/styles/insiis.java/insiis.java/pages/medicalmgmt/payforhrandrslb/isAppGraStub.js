//ODA Generated JavaScript Stub for PayForEspeialServantVS.java.isAppGra
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="isAppGraStub.js"></script>
function isAppGra(reDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.reDTO = reDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/payforespecialservant/IsAppGraAction.do?method=isAppGra',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

