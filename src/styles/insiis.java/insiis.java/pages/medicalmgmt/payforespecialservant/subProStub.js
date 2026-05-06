//ODA Generated JavaScript Stub for PayForEspeialServantVS.java.subPro
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="subProStub.js"></script>
function subPro(reDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.reDTO = reDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/payforespecialservant/SubProAction.do?method=subPro',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

