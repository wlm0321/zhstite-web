//ODA Generated JavaScript Stub for PayForEspeialServantVS.java.subCardNum
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="subCardNumStub.js"></script>
function subCardNum(reDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.reDTO = reDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/payforespecialservant/SubCardNumAction.do?method=subCardNum',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

