//ODA Generated JavaScript Stub for PayForFrAndRslbVS.java.calcNorm
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcNormStub.js"></script>
function calcNorm(pfesdto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.pfesdto = pfesdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/payforhrandrslb/CalcNormAction.do?method=calcNorm',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

