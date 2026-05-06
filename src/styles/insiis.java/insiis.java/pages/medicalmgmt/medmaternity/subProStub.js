//ODA Generated JavaScript Stub for MedMaternityVS.java.subPro
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="subProStub.js"></script>
function subPro(ekz030,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ekz030 = ekz030;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medmaternity/SubProAction.do?method=subPro',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

