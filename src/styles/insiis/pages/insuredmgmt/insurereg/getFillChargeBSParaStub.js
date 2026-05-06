//ODA Generated JavaScript Stub for InsureRegVS.java.getFillChargeBSPara
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getFillChargeBSParaStub.js"></script>
function getFillChargeBSPara(aaz002,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz002 = aaz002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/GetFillChargeBSParaAction.do?method=getFillChargeBSPara',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

