//ODA Generated JavaScript Stub for DiseaseMgmtVS.java.validAka020
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="validAka020Stub.js"></script>
function validAka020(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/diseasemgmt/ValidAka020Action.do?method=validAka020',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

