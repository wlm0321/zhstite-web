//ODA Generated JavaScript Stub for MedMaternityVS.java.checkInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkInfoStub.js"></script>
function checkInfo(imDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.imDTO = imDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medmaternity/CheckInfoAction.do?method=checkInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

